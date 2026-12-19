package com.wakafcorner.pro.Utility;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.content.Context;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.Volley;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

public class Saldo {

    public interface SaldoCallback {
        void onSuccess(String mst_saldo_jumlah);
        void onError(String errorMessage);
    }

    public static void getSaldo(Context context, String str_mst_user_kode, String str_mst_user_token, SaldoCallback callback) {
        try {
            // GENERATE TOKEN BAREAR
            final String str_token_bearer = Bearer.generateToken();
            final String v_mst_user_kode = encrypt(str_mst_user_kode, Key.key);

            Cache stringRequest = new Cache(Request.Method.POST, Server.api_home_activity_saldo, new Response.Listener<NetworkResponse>() {
                @Override
                public void onResponse(NetworkResponse response) {
                    try {
                        final String jsonString = new String(response.data, HttpHeaderParser.parseCharset(response.headers));
                        JSONObject jsonObjectResponse = new JSONObject(jsonString);

                        String status = jsonObjectResponse.getString("status");
                        String data = jsonObjectResponse.getString("data");

                        if (status.equals("001")) {
                            JSONObject jsonObjectData = new JSONObject(data);
                            String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                            String value = decrypt(jsonObjectData.getString("value"), token);
                            JSONObject jsonObjectValue = new JSONObject(value);

                            JSONArray jsonArray = jsonObjectValue.getJSONArray("saldo");
                            if (jsonArray.length() > 0) {
                                JSONObject object = jsonArray.getJSONObject(0);
                                String mst_saldo_jumlah = decrypt(object.getString("mst_saldo_jumlah").trim(), Key.key);
                                callback.onSuccess(mst_saldo_jumlah);
                            } else {
                                callback.onError("Saldo tidak ditemukan :)");
                            }

                        } else {
                            callback.onError("Gagal memuat: " + status);
                        }

                    } catch (UnsupportedEncodingException | JSONException e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                        callback.onError("Terjadi kesalahan saat memuat saldo :)");
                    }
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    error.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(error);
                    callback.onError("Gagal memuat saldo :)");
                }
            }) {
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer " + str_token_bearer);
                    headers.put("api-key", str_mst_user_token);
                    return headers;
                }

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("mst_user_kode", v_mst_user_kode);
                    return params;
                }
            };

            stringRequest.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

            RequestQueue requestQueue = Volley.newRequestQueue(context);
            requestQueue.add(stringRequest);
        } catch (Exception e) {
            e.printStackTrace();
            callback.onError("Terjadi kesalahan :)");
        }
    }
}

