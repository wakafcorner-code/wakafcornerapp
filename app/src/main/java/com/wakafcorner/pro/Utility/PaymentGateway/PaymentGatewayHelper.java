package com.wakafcorner.pro.Utility.PaymentGateway;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.browser.customtabs.CustomTabsIntent;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class PaymentGatewayHelper {

    public interface PaymentGatewayCallback {
        void onSuccess(String status, String message, String paymentUrl, JSONObject data);
        void onError(String errorMessage);
    }

    /**
     * Topup (Deposit) via Payment Gateway (DOKU, Midtrans, Xendit)
     */
    public static void processTopup(final Context context,
                                    final String provider,
                                    final String orderId,
                                    final String amount,
                                    final String customerName,
                                    final String customerEmail,
                                    final String customerPhone,
                                    final String description,
                                    final PaymentGatewayCallback callback) {

        try {
            RequestQueue queue = Volley.newRequestQueue(context);

            StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_payment_gateway_topup,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            try {
                                JSONObject jsonResponse = new JSONObject(response);
                                boolean isSuccess = jsonResponse.optBoolean("success", false) ||
                                        "001".equals(jsonResponse.optString("status")) ||
                                        "200".equals(jsonResponse.optString("status"));

                                String message = jsonResponse.optString("message", jsonResponse.optString("pesan", "Berhasil"));
                                String statusStr = jsonResponse.optString("status", isSuccess ? "001" : "400");
                                JSONObject dataObj = jsonResponse.optJSONObject("data");

                                String paymentUrl = "";
                                if (dataObj != null) {
                                    // Handle Midtrans redirect_url, Xendit invoice_url, DOKU response.payment.url
                                    paymentUrl = dataObj.optString("redirect_url",
                                            dataObj.optString("invoice_url",
                                                    dataObj.optString("payment_url",
                                                            dataObj.optString("url", ""))));

                                    if (TextUtils.isEmpty(paymentUrl) && dataObj.has("response")) {
                                        JSONObject subResponse = dataObj.optJSONObject("response");
                                        if (subResponse != null && subResponse.has("payment")) {
                                            JSONObject paymentObj = subResponse.optJSONObject("payment");
                                            if (paymentObj != null) {
                                                paymentUrl = paymentObj.optString("url", "");
                                            }
                                        }
                                    }
                                }

                                if (isSuccess) {
                                    if (!TextUtils.isEmpty(paymentUrl)) {
                                        openPaymentUrl(context, paymentUrl);
                                    }
                                    if (callback != null) {
                                        callback.onSuccess(statusStr, message, paymentUrl, dataObj);
                                    }
                                } else {
                                    if (callback != null) {
                                        callback.onError(message);
                                    }
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                                FirebaseCrashlytics.getInstance().recordException(e);
                                if (callback != null) {
                                    callback.onError("Gagal memproses respon data.");
                                }
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (callback != null) {
                                callback.onError("Terjadi kesalahan jaringan.");
                            }
                        }
                    }) {

                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", Bearer.generateToken());
                    headers.put("key", Key.key);
                    headers.put("keytoken", Key.keytoken);
                    return headers;
                }

                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();
                    params.put("provider", provider);
                    params.put("order_id", orderId);
                    params.put("amount", amount);
                    params.put("customer_name", customerName);
                    params.put("customer_email", customerEmail);
                    params.put("customer_phone", customerPhone);
                    params.put("description", description);
                    return params;
                }
            };

            stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                    20000,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

            queue.add(stringRequest);

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
            if (callback != null) {
                callback.onError(e.getMessage());
            }
        }
    }

    /**
     * Transfer (Disbursement) via Payment Gateway (DOKU, Midtrans, Xendit)
     */
    public static void processTransfer(final Context context,
                                       final String provider,
                                       final String referenceId,
                                       final String amount,
                                       final String bankCode,
                                       final String accountNumber,
                                       final String accountName,
                                       final String description,
                                       final String email,
                                       final PaymentGatewayCallback callback) {

        try {
            RequestQueue queue = Volley.newRequestQueue(context);

            StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_payment_gateway_transfer,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            try {
                                JSONObject jsonResponse = new JSONObject(response);
                                boolean isSuccess = jsonResponse.optBoolean("success", false) ||
                                        "001".equals(jsonResponse.optString("status")) ||
                                        "200".equals(jsonResponse.optString("status"));

                                String message = jsonResponse.optString("message", jsonResponse.optString("pesan", "Proses transfer berhasil"));
                                String statusStr = jsonResponse.optString("status", isSuccess ? "001" : "400");
                                JSONObject dataObj = jsonResponse.optJSONObject("data");

                                if (isSuccess) {
                                    if (callback != null) {
                                        callback.onSuccess(statusStr, message, "", dataObj);
                                    }
                                } else {
                                    if (callback != null) {
                                        callback.onError(message);
                                    }
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                                FirebaseCrashlytics.getInstance().recordException(e);
                                if (callback != null) {
                                    callback.onError("Gagal memproses data respon transfer.");
                                }
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (callback != null) {
                                callback.onError("Terjadi kesalahan jaringan.");
                            }
                        }
                    }) {

                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", Bearer.generateToken());
                    headers.put("key", Key.key);
                    headers.put("keytoken", Key.keytoken);
                    return headers;
                }

                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();
                    params.put("provider", provider);
                    params.put("reference_id", referenceId);
                    params.put("amount", amount);
                    params.put("bank_code", bankCode);
                    params.put("account_number", accountNumber);
                    params.put("account_name", accountName);
                    params.put("description", description);
                    params.put("email", email);
                    return params;
                }
            };

            stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                    20000,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

            queue.add(stringRequest);

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
            if (callback != null) {
                callback.onError(e.getMessage());
            }
        }
    }

    /**
     * Utility method to open payment URL using Custom Tabs
     */
    public static void openPaymentUrl(Context context, String url) {
        try {
            if (!TextUtils.isEmpty(url)) {
                CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                CustomTabsIntent customTabsIntent = builder.build();
                customTabsIntent.launchUrl(context, Uri.parse(url));
            } else {
                Toast.makeText(context, "URL Pembayaran tidak valid", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
}