package com.facebook.login;

import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import defpackage.b4f;
import defpackage.h4f;
import defpackage.nb9;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b4f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DeviceAuthDialog b;

    public /* synthetic */ a(DeviceAuthDialog deviceAuthDialog, byte b) {
        this.a = b;
        this.b = deviceAuthDialog;
    }

    @Override // defpackage.b4f
    public final void a(h4f h4fVar) {
        byte b = this.a;
        DeviceAuthDialog deviceAuthDialog = this.b;
        switch (b) {
            case 0:
                h4fVar.getClass();
                if (!deviceAuthDialog.z) {
                    FacebookRequestError facebookRequestError = h4fVar.c;
                    if (facebookRequestError != null) {
                        FacebookException facebookException = facebookRequestError.j;
                        if (facebookException == null) {
                            facebookException = new FacebookException();
                        }
                        deviceAuthDialog.f0(facebookException);
                    } else {
                        JSONObject jSONObject = h4fVar.b;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        DeviceAuthDialog.RequestState requestState = new DeviceAuthDialog.RequestState();
                        try {
                            String string = jSONObject.getString("user_code");
                            requestState.c = string;
                            requestState.b = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{string}, 1));
                            requestState.d = jSONObject.getString("code");
                            requestState.e = jSONObject.getLong("interval");
                            deviceAuthDialog.j0(requestState);
                        } catch (JSONException e) {
                            deviceAuthDialog.f0(new FacebookException(e));
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                h4fVar.getClass();
                if (!deviceAuthDialog.v.get()) {
                    FacebookRequestError facebookRequestError2 = h4fVar.c;
                    if (facebookRequestError2 != null) {
                        int i = facebookRequestError2.d;
                        if (i == 1349174 || i == 1349172) {
                            deviceAuthDialog.i0();
                        } else if (i == 1349152) {
                            DeviceAuthDialog.RequestState requestState2 = deviceAuthDialog.y;
                            if (requestState2 != null) {
                                nb9 nb9Var = nb9.a;
                                nb9.a(requestState2.c);
                            }
                            LoginClient.Request request = deviceAuthDialog.B;
                            if (request == null) {
                                deviceAuthDialog.e0();
                            } else {
                                deviceAuthDialog.k0(request);
                            }
                        } else if (i != 1349173) {
                            FacebookException facebookException2 = facebookRequestError2.j;
                            if (facebookException2 == null) {
                                facebookException2 = new FacebookException();
                            }
                            deviceAuthDialog.f0(facebookException2);
                        } else {
                            deviceAuthDialog.e0();
                        }
                    } else {
                        try {
                            JSONObject jSONObject2 = h4fVar.b;
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            String string2 = jSONObject2.getString("access_token");
                            string2.getClass();
                            deviceAuthDialog.g0(jSONObject2.getLong("expires_in"), Long.valueOf(jSONObject2.optLong("data_access_expiration_time")), string2);
                        } catch (JSONException e2) {
                            deviceAuthDialog.f0(new FacebookException(e2));
                        }
                    }
                    break;
                }
                break;
        }
    }
}
