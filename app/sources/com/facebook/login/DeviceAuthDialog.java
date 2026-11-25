package com.facebook.login;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.R;
import com.facebook.AccessToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.google.zxing.WriterException;
import defpackage.anw;
import defpackage.ao1;
import defpackage.avc;
import defpackage.b4f;
import defpackage.bb20;
import defpackage.c5q;
import defpackage.cc3;
import defpackage.e4f;
import defpackage.f4f;
import defpackage.go;
import defpackage.h4f;
import defpackage.i7;
import defpackage.ig5;
import defpackage.jq6;
import defpackage.k530;
import defpackage.l13;
import defpackage.lr6;
import defpackage.naa;
import defpackage.nb9;
import defpackage.ow6;
import defpackage.qp6;
import defpackage.roy;
import defpackage.s620;
import defpackage.v4g;
import defpackage.vs5;
import defpackage.x99;
import defpackage.xuc;
import defpackage.y8c;
import defpackage.y99;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/facebook/login/DeviceAuthDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "c5q", "x99", "RequestState", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class DeviceAuthDialog extends DialogFragment {
    public boolean A;
    public LoginClient.Request B;
    public View r;
    public TextView s;
    public TextView t;
    public DeviceAuthMethodHandler u;
    public final AtomicBoolean v = new AtomicBoolean();
    public volatile f4f w;
    public volatile ScheduledFuture x;
    public volatile RequestState y;
    public boolean z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/DeviceAuthDialog$RequestState;", "Landroid/os/Parcelable;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class RequestState implements Parcelable {
        public static final Parcelable.Creator<RequestState> CREATOR = new a();
        public String b;
        public String c;
        public String d;
        public long e;
        public long f;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/DeviceAuthDialog$RequestState$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/DeviceAuthDialog$RequestState;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<RequestState> {
            @Override // android.os.Parcelable.Creator
            public final RequestState createFromParcel(Parcel parcel) {
                parcel.getClass();
                RequestState requestState = new RequestState();
                requestState.b = parcel.readString();
                requestState.c = parcel.readString();
                requestState.d = parcel.readString();
                requestState.e = parcel.readLong();
                requestState.f = parcel.readLong();
                return requestState;
            }

            @Override // android.os.Parcelable.Creator
            public final RequestState[] newArray(int i) {
                return new RequestState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
            parcel.writeLong(this.e);
            parcel.writeLong(this.f);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        y99 y99Var = new y99(requireActivity(), R.style.com_facebook_auth_dialog);
        y99Var.setContentView(d0(nb9.c() && !this.A));
        return y99Var;
    }

    public final void c0(String str, x99 x99Var, String str2, Date date, Date date2) {
        DeviceAuthMethodHandler deviceAuthMethodHandler = this.u;
        if (deviceAuthMethodHandler != null) {
            String strB = y8c.b();
            ArrayList arrayList = x99Var.a;
            ArrayList arrayList2 = x99Var.b;
            ArrayList arrayList3 = x99Var.c;
            i7 i7Var = i7.DEVICE_AUTH;
            str2.getClass();
            str.getClass();
            AccessToken accessToken = new AccessToken(str2, strB, str, arrayList, arrayList2, arrayList3, i7Var, date, null, date2, "facebook");
            Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
            deviceAuthMethodHandler.e().e(new LoginClient.Result(deviceAuthMethodHandler.e().h, c.SUCCESS, accessToken, null, null));
        }
        Dialog dialog = this.m;
        if (dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    public final View d0(boolean z) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(z ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment, (ViewGroup) null);
        viewInflate.getClass();
        View viewFindViewById = viewInflate.findViewById(R.id.progress_bar);
        viewFindViewById.getClass();
        this.r = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.confirmation_code);
        if (viewFindViewById2 == null) {
            k530.j("null cannot be cast to non-null type android.widget.TextView");
            return null;
        }
        this.s = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.cancel_button);
        if (viewFindViewById3 == null) {
            k530.j("null cannot be cast to non-null type android.widget.Button");
            return null;
        }
        ((Button) viewFindViewById3).setOnClickListener(new go(this, (byte) 10));
        View viewFindViewById4 = viewInflate.findViewById(R.id.com_facebook_device_auth_instructions);
        if (viewFindViewById4 == null) {
            k530.j("null cannot be cast to non-null type android.widget.TextView");
            return null;
        }
        TextView textView = (TextView) viewFindViewById4;
        this.t = textView;
        textView.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
        return viewInflate;
    }

    public final void e0() {
        if (this.v.compareAndSet(false, true)) {
            RequestState requestState = this.y;
            if (requestState != null) {
                nb9 nb9Var = nb9.a;
                nb9.a(requestState.c);
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.u;
            if (deviceAuthMethodHandler != null) {
                Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
                deviceAuthMethodHandler.e().e(new LoginClient.Result(deviceAuthMethodHandler.e().h, c.CANCEL, null, "User canceled log in.", null));
            }
            Dialog dialog = this.m;
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void f0(FacebookException facebookException) {
        if (this.v.compareAndSet(false, true)) {
            RequestState requestState = this.y;
            if (requestState != null) {
                nb9 nb9Var = nb9.a;
                nb9.a(requestState.c);
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.u;
            if (deviceAuthMethodHandler != null) {
                Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
                deviceAuthMethodHandler.e().e(d.a(deviceAuthMethodHandler.e().h, null, facebookException.getMessage(), null));
            }
            Dialog dialog = this.m;
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void g0(long j, Long l, final String str) {
        Date date;
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        if (j != 0) {
            date = new Date((j * 1000) + new Date().getTime());
        } else {
            date = null;
        }
        final Date date2 = l.longValue() != 0 ? new Date(l.longValue() * 1000) : null;
        AccessToken accessToken = new AccessToken(str, y8c.b(), "0", null, null, null, null, date, null, date2);
        final Date date3 = date;
        String str2 = e4f.j;
        e4f e4fVarN = jq6.N(accessToken, "me", new b4f() { // from class: com.facebook.login.b
            @Override // defpackage.b4f
            public final void a(h4f h4fVar) {
                EnumSet enumSet;
                final DeviceAuthDialog deviceAuthDialog = this.a;
                final String str3 = str;
                final Date date4 = date3;
                final Date date5 = date2;
                str3.getClass();
                h4fVar.getClass();
                if (deviceAuthDialog.v.get()) {
                    return;
                }
                FacebookRequestError facebookRequestError = h4fVar.c;
                if (facebookRequestError != null) {
                    FacebookException facebookException = facebookRequestError.j;
                    if (facebookException == null) {
                        facebookException = new FacebookException();
                    }
                    deviceAuthDialog.f0(facebookException);
                    return;
                }
                try {
                    JSONObject jSONObject = h4fVar.b;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    final String string = jSONObject.getString("id");
                    string.getClass();
                    final x99 x99VarZ = c5q.z(jSONObject);
                    String string2 = jSONObject.getString("name");
                    string2.getClass();
                    DeviceAuthDialog.RequestState requestState = deviceAuthDialog.y;
                    if (requestState != null) {
                        nb9 nb9Var = nb9.a;
                        nb9.a(requestState.c);
                    }
                    avc avcVar = avc.a;
                    xuc xucVarB = avc.b(y8c.b());
                    Boolean boolValueOf = null;
                    if (xucVarB != null && (enumSet = xucVarB.c) != null) {
                        boolValueOf = Boolean.valueOf(enumSet.contains(anw.RequireConfirm));
                    }
                    if (!Intrinsics.f(boolValueOf, Boolean.TRUE) || deviceAuthDialog.A) {
                        deviceAuthDialog.c0(string, x99VarZ, str3, date4, date5);
                        return;
                    }
                    deviceAuthDialog.A = true;
                    String string3 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_title);
                    string3.getClass();
                    String string4 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
                    string4.getClass();
                    String string5 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_cancel);
                    string5.getClass();
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{string2}, 1));
                    AlertDialog.Builder builder = new AlertDialog.Builder(deviceAuthDialog.getContext());
                    builder.setMessage(string3).setCancelable(true).setNegativeButton(str4, new DialogInterface.OnClickListener() { // from class: w99
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            String str5 = string;
                            str5.getClass();
                            String str6 = str3;
                            str6.getClass();
                            deviceAuthDialog.c0(str5, x99VarZ, str6, date4, date5);
                        }
                    }).setPositiveButton(string5, new ow6(deviceAuthDialog, (byte) 1));
                    builder.create().show();
                } catch (JSONException e) {
                    deviceAuthDialog.f0(new FacebookException(e));
                }
            }
        });
        e4fVarN.k(v4g.GET);
        e4fVarN.d = bundle;
        e4fVarN.d();
    }

    public final void h0() {
        RequestState requestState = this.y;
        if (requestState != null) {
            requestState.f = new Date().getTime();
        }
        Bundle bundle = new Bundle();
        RequestState requestState2 = this.y;
        bundle.putString("code", requestState2 == null ? null : requestState2.d);
        StringBuilder sb = new StringBuilder(y8c.b());
        sb.append('|');
        roy.m();
        String str = y8c.f;
        if (str == null) {
            lr6.k("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
            return;
        }
        sb.append(str);
        bundle.putString("access_token", sb.toString());
        this.w = new e4f(null, "device/login_status", bundle, v4g.POST, new a(this, (byte) 1)).d();
    }

    public final void i0() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        RequestState requestState = this.y;
        Long lValueOf = requestState == null ? null : Long.valueOf(requestState.e);
        if (lValueOf != null) {
            synchronized (DeviceAuthMethodHandler.e) {
                scheduledThreadPoolExecutor = DeviceAuthMethodHandler.f;
                if (scheduledThreadPoolExecutor == null) {
                    scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
                    DeviceAuthMethodHandler.f = scheduledThreadPoolExecutor;
                }
            }
            this.x = scheduledThreadPoolExecutor.schedule(new ig5((Object) this, (byte) 18), lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    public final void j0(RequestState requestState) {
        Bitmap bitmapCreateBitmap;
        this.y = requestState;
        TextView textView = this.s;
        if (textView == null) {
            Intrinsics.l("confirmationCode");
            throw null;
        }
        textView.setText(requestState.c);
        nb9 nb9Var = nb9.a;
        String str = requestState.b;
        boolean zD = false;
        if (qp6.a.contains(nb9.class)) {
            bitmapCreateBitmap = null;
        } else {
            try {
                EnumMap enumMap = new EnumMap(naa.class);
                enumMap.put(naa.MARGIN, 2);
                try {
                    cc3 cc3VarK = new vs5().k(str, l13.QR_CODE, enumMap);
                    int i = cc3VarK.c;
                    int i2 = cc3VarK.b;
                    int[] iArr = new int[i * i2];
                    if (i > 0) {
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            int i5 = i3 * i2;
                            if (i2 > 0) {
                                int i6 = 0;
                                while (true) {
                                    int i7 = i6 + 1;
                                    iArr[i5 + i6] = cc3VarK.a(i6, i3) ? -16777216 : -1;
                                    if (i7 >= i2) {
                                        break;
                                    } else {
                                        i6 = i7;
                                    }
                                }
                            }
                            if (i4 >= i) {
                                break;
                            } else {
                                i3 = i4;
                            }
                        }
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    try {
                        bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i);
                    } catch (WriterException unused) {
                    }
                } catch (WriterException unused2) {
                    bitmapCreateBitmap = null;
                }
            } catch (Throwable th) {
                qp6.a(nb9.class, th);
            }
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapCreateBitmap);
        TextView textView2 = this.t;
        if (textView2 == null) {
            Intrinsics.l("instructions");
            throw null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.s;
        if (textView3 == null) {
            Intrinsics.l("confirmationCode");
            throw null;
        }
        textView3.setVisibility(0);
        View view = this.r;
        if (view == null) {
            Intrinsics.l("progressBar");
            throw null;
        }
        view.setVisibility(8);
        if (!this.A) {
            nb9 nb9Var2 = nb9.a;
            String str2 = requestState.c;
            if (!qp6.a.contains(nb9.class)) {
                try {
                    if (nb9.c()) {
                        zD = nb9.a.d(str2);
                    }
                } catch (Throwable th2) {
                    qp6.a(nb9.class, th2);
                }
            }
            if (zD) {
                ao1 ao1Var = new ao1(getContext(), (String) null);
                y8c y8cVar = y8c.a;
                if (s620.b()) {
                    ao1Var.f(null, "fb_smart_login_service");
                }
            }
        }
        if (requestState.f != 0 && (new Date().getTime() - requestState.f) - (requestState.e * 1000) < 0) {
            i0();
        } else {
            h0();
        }
    }

    public final void k0(LoginClient.Request request) {
        request.getClass();
        this.B = request;
        Bundle bundle = new Bundle();
        bundle.putString(Action.SCOPE_ATTRIBUTE, TextUtils.join(",", request.c));
        String str = request.h;
        if (!bb20.c0(str)) {
            bundle.putString("redirect_uri", str);
        }
        String str2 = request.j;
        if (!bb20.c0(str2)) {
            bundle.putString("target_user_id", str2);
        }
        StringBuilder sb = new StringBuilder(y8c.b());
        sb.append('|');
        roy.m();
        String str3 = y8c.f;
        if (str3 == null) {
            lr6.k("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
            return;
        }
        sb.append(str3);
        bundle.putString("access_token", sb.toString());
        nb9 nb9Var = nb9.a;
        String str4 = null;
        if (!qp6.a.contains(nb9.class)) {
            try {
                HashMap map = new HashMap();
                String str5 = Build.DEVICE;
                str5.getClass();
                map.put("device", str5);
                String str6 = Build.MODEL;
                str6.getClass();
                map.put("model", str6);
                String string = new JSONObject(map).toString();
                string.getClass();
                str4 = string;
            } catch (Throwable th) {
                qp6.a(nb9.class, th);
            }
        }
        bundle.putString("device_info", str4);
        new e4f(null, "device/login", bundle, v4g.POST, new a(this, (byte) 0)).d();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RequestState requestState;
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        LoginFragment loginFragment = (LoginFragment) ((FacebookActivity) requireActivity()).c;
        this.u = (DeviceAuthMethodHandler) (loginFragment == null ? null : loginFragment.T().h());
        if (bundle == null || (requestState = (RequestState) bundle.getParcelable("request_state")) == null) {
            return viewOnCreateView;
        }
        j0(requestState);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.z = true;
        this.v.set(true);
        super.onDestroyView();
        f4f f4fVar = this.w;
        if (f4fVar != null) {
            f4fVar.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.x;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        if (this.z) {
            return;
        }
        e0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        if (this.y != null) {
            bundle.putParcelable("request_state", this.y);
        }
    }
}
