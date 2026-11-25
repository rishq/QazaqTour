package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.widget.Toast;
import com.alltrails.alltrails.R;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cc2 implements DialogInterface.OnClickListener {
    public final Context b;
    public List c;
    public sx d;
    public sx e;
    public sx f;
    public uoj g;
    public MapTelemetry h;
    public MapGeofencingConsent i;

    public cc2(Context context) {
        context.getClass();
        this.b = context;
    }

    public final rx a() {
        boolean zHasValue;
        int[] iArr = kwr.j;
        Context context = this.b;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes.getClass();
        try {
            zHasValue = typedArrayObtainStyledAttributes.hasValue(117);
        } catch (Throwable unused) {
            zHasValue = false;
        }
        rx rxVar = zHasValue ? new rx(context) : new rx(new qj6(context, R.style.Theme_AppCompat_DayNight_Dialog_Alert));
        typedArrayObtainStyledAttributes.recycle();
        return rxVar;
    }

    public final void b(String str) {
        Context context = this.b;
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, R.string.mapbox_attributionErrorNoBrowser, 1).show();
        } catch (Throwable th) {
            Toast.makeText(context, th.getLocalizedMessage(), 1).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v17, types: [zb2] */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.getClass();
        List list = this.c;
        if (list == null) {
            Intrinsics.l("attributionList");
            throw null;
        }
        wb2 wb2Var = (wb2) list.get(i);
        String strA = wb2Var.a();
        final byte b = 1;
        final byte b2 = 0;
        if (Intrinsics.f(strA, "https://www.mapbox.com/telemetry/")) {
            rx rxVarA = a();
            rxVarA.i(R.string.mapbox_attributionTelemetryTitle);
            rxVarA.d(R.string.mapbox_attributionTelemetryMessage);
            rxVarA.setPositiveButton(R.string.mapbox_attributionTelemetryPositive, new DialogInterface.OnClickListener(this) { // from class: zb2
                public final /* synthetic */ cc2 c;

                {
                    this.c = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface2, int i2) {
                    byte b3 = b2;
                    cc2 cc2Var = this.c;
                    switch (b3) {
                        case 0:
                            MapTelemetry mapTelemetry = cc2Var.h;
                            if (mapTelemetry != null) {
                                mapTelemetry.setUserTelemetryRequestState(true);
                            }
                            dialogInterface2.cancel();
                            break;
                        case 1:
                            String string = cc2Var.b.getResources().getString(R.string.mapbox_telemetryLink);
                            string.getClass();
                            cc2Var.b(string);
                            dialogInterface2.cancel();
                            break;
                        default:
                            MapTelemetry mapTelemetry2 = cc2Var.h;
                            if (mapTelemetry2 != null) {
                                mapTelemetry2.setUserTelemetryRequestState(false);
                            }
                            dialogInterface2.cancel();
                            break;
                    }
                }
            });
            rxVarA.f(new DialogInterface.OnClickListener(this) { // from class: zb2
                public final /* synthetic */ cc2 c;

                {
                    this.c = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface2, int i2) {
                    byte b3 = b;
                    cc2 cc2Var = this.c;
                    switch (b3) {
                        case 0:
                            MapTelemetry mapTelemetry = cc2Var.h;
                            if (mapTelemetry != null) {
                                mapTelemetry.setUserTelemetryRequestState(true);
                            }
                            dialogInterface2.cancel();
                            break;
                        case 1:
                            String string = cc2Var.b.getResources().getString(R.string.mapbox_telemetryLink);
                            string.getClass();
                            cc2Var.b(string);
                            dialogInterface2.cancel();
                            break;
                        default:
                            MapTelemetry mapTelemetry2 = cc2Var.h;
                            if (mapTelemetry2 != null) {
                                mapTelemetry2.setUserTelemetryRequestState(false);
                            }
                            dialogInterface2.cancel();
                            break;
                    }
                }
            });
            final byte b3 = 2;
            rxVarA.setNegativeButton(R.string.mapbox_attributionTelemetryNegative, new DialogInterface.OnClickListener(this) { // from class: zb2
                public final /* synthetic */ cc2 c;

                {
                    this.c = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface2, int i2) {
                    byte b4 = b3;
                    cc2 cc2Var = this.c;
                    switch (b4) {
                        case 0:
                            MapTelemetry mapTelemetry = cc2Var.h;
                            if (mapTelemetry != null) {
                                mapTelemetry.setUserTelemetryRequestState(true);
                            }
                            dialogInterface2.cancel();
                            break;
                        case 1:
                            String string = cc2Var.b.getResources().getString(R.string.mapbox_telemetryLink);
                            string.getClass();
                            cc2Var.b(string);
                            dialogInterface2.cancel();
                            break;
                        default:
                            MapTelemetry mapTelemetry2 = cc2Var.h;
                            if (mapTelemetry2 != null) {
                                mapTelemetry2.setUserTelemetryRequestState(false);
                            }
                            dialogInterface2.cancel();
                            break;
                    }
                }
            });
            this.e = rxVarA.j();
            return;
        }
        if (!Intrinsics.f(strA, "geofencing_url_marker")) {
            String strA2 = wb2Var.a();
            uoj uojVar = this.g;
            if (uojVar != null && StringsKt.L(strA2, "contribute", false)) {
                strA2 = uojVar.a(this.b);
            }
            if (strA2.length() > 0) {
                b(strA2);
                return;
            }
            return;
        }
        rx rxVarA2 = a();
        rxVarA2.i(R.string.mapbox_attributionGeofencingTitle);
        rxVarA2.d(R.string.mapbox_attributionGeofencingMessage);
        MapGeofencingConsent mapGeofencingConsent = this.i;
        boolean userConsent = mapGeofencingConsent != null ? mapGeofencingConsent.getUserConsent() : false;
        int i2 = userConsent ? R.string.mapbox_attributionGeofencingConsentedPositive : R.string.mapbox_attributionGeofencingRevokedPositive;
        int i3 = userConsent ? R.string.mapbox_attributionGeofencingConsentedNegative : R.string.mapbox_attributionGeofencingRevokedNegative;
        final r82 r82Var = new r82(b);
        rxVarA2.setPositiveButton(i2, new DialogInterface.OnClickListener(this) { // from class: ac2
            public final /* synthetic */ cc2 c;

            {
                this.c = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i4) {
                byte b4 = b2;
                r82 r82Var2 = r82Var;
                cc2 cc2Var = this.c;
                switch (b4) {
                    case 0:
                        MapGeofencingConsent mapGeofencingConsent2 = cc2Var.i;
                        if (mapGeofencingConsent2 != null) {
                            mapGeofencingConsent2.setUserConsent(true, r82Var2);
                        }
                        dialogInterface2.cancel();
                        break;
                    default:
                        MapGeofencingConsent mapGeofencingConsent3 = cc2Var.i;
                        if (mapGeofencingConsent3 != null) {
                            mapGeofencingConsent3.setUserConsent(false, r82Var2);
                        }
                        dialogInterface2.cancel();
                        break;
                }
            }
        });
        rxVarA2.setNegativeButton(i3, new DialogInterface.OnClickListener(this) { // from class: ac2
            public final /* synthetic */ cc2 c;

            {
                this.c = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i4) {
                byte b4 = b;
                r82 r82Var2 = r82Var;
                cc2 cc2Var = this.c;
                switch (b4) {
                    case 0:
                        MapGeofencingConsent mapGeofencingConsent2 = cc2Var.i;
                        if (mapGeofencingConsent2 != null) {
                            mapGeofencingConsent2.setUserConsent(true, r82Var2);
                        }
                        dialogInterface2.cancel();
                        break;
                    default:
                        MapGeofencingConsent mapGeofencingConsent3 = cc2Var.i;
                        if (mapGeofencingConsent3 != null) {
                            mapGeofencingConsent3.setUserConsent(false, r82Var2);
                        }
                        dialogInterface2.cancel();
                        break;
                }
            }
        });
        this.f = rxVarA2.j();
    }
}
