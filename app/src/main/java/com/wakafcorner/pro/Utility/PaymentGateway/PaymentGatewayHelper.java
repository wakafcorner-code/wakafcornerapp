package com.wakafcorner.pro.Utility.PaymentGateway;

import android.content.Context;
import android.net.Uri;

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
        void onSuccess(String message, String url);
        void onError(String message);
    }

    public static void processTopup(Context context, String provider, String orderId, String amount,
                                    String customerName, String customerEmail, String customerPhone,
                                    String description, PaymentGatewayCallback callback) {
        RequestQueue requestQueue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_payment_gateway_topup,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String status = jsonObject.optString("status", "");
                            String message = jsonObject.optString("message", jsonObject.optString("pesan", ""));

                            if (status.equals("000") || status.equals("200") || status.equals("001") || status.equalsIgnoreCase("success")) {
                                String url = "";
                                if (jsonObject.has("redirect_url")) {
                                    url = jsonObject.getString("redirect_url");
                                } else if (jsonObject.has("invoice_url")) {
                                    url = jsonObject.getString("invoice_url");
                                } else if (jsonObject.has("payment_url")) {
                                    url = jsonObject.getString("payment_url");
                                } else if (jsonObject.has("data")) {
                                    JSONObject dataObj = jsonObject.getJSONObject("data");
                                    url = dataObj.optString("redirect_url", dataObj.optString("invoice_url", dataObj.optString("payment_url", "")));
                                }

                                if (!url.isEmpty()) {
                                    openCustomTab(context, url);
                                }
                                if (callback != null) {
                                    callback.onSuccess(message, url);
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
                                callback.onError("Gagal memproses data payment gateway.");
                            }
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        if (callback != null) {
                            callback.onError("Gagal terhubung ke server payment gateway.");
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
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("provider", provider != null ? provider : "");
                params.put("order_id", orderId != null ? orderId : "");
                params.put("amount", amount != null ? amount : "");
                params.put("customer_name", customerName != null ? customerName : "");
                params.put("customer_email", customerEmail != null ? customerEmail : "");
                params.put("customer_phone", customerPhone != null ? customerPhone : "");
                params.put("description", description != null ? description : "");
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                30000,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));
        requestQueue.add(stringRequest);
    }

    public static void processTransfer(Context context, String provider, String referenceId, String amount,
                                       String bankCode, String accountNumber, String accountName,
                                       String description, String email, PaymentGatewayCallback callback) {
        RequestQueue requestQueue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_payment_gateway_transfer,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String status = jsonObject.optString("status", "");
                            String message = jsonObject.optString("message", jsonObject.optString("pesan", ""));

                            if (status.equals("000") || status.equals("200") || status.equals("001") || status.equalsIgnoreCase("success")) {
                                String url = "";
                                if (jsonObject.has("redirect_url")) {
                                    url = jsonObject.getString("redirect_url");
                                } else if (jsonObject.has("invoice_url")) {
                                    url = jsonObject.getString("invoice_url");
                                } else if (jsonObject.has("payment_url")) {
                                    url = jsonObject.getString("payment_url");
                                }

                                if (!url.isEmpty()) {
                                    openCustomTab(context, url);
                                }
                                if (callback != null) {
                                    callback.onSuccess(message, url);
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
                                callback.onError("Gagal memproses data transfer payment gateway.");
                            }
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        if (callback != null) {
                            callback.onError("Gagal terhubung ke server payment gateway.");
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
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("provider", provider != null ? provider : "");
                params.put("reference_id", referenceId != null ? referenceId : "");
                params.put("amount", amount != null ? amount : "");
                params.put("bank_code", bankCode != null ? bankCode : "");
                params.put("account_number", accountNumber != null ? accountNumber : "");
                params.put("account_name", accountName != null ? accountName : "");
                params.put("description", description != null ? description : "");
                params.put("email", email != null ? email : "");
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                30000,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));
        requestQueue.add(stringRequest);
    }

    public static void openCustomTab(Context context, String url) {
        try {
            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
            CustomTabsIntent customTabsIntent = builder.build();
            customTabsIntent.launchUrl(context, Uri.parse(url));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
}