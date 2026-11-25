package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jp40 extends x0 {
    public final /* synthetic */ byte d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp40(Context context) {
        super((byte) 18);
        this.d = (byte) 1;
        this.e = context;
    }

    @Override // defpackage.x0
    public final void A1() {
        BitmapDrawable bitmapDrawable;
        boolean zB = false;
        switch (this.d) {
            case 0:
                lp40 lp40Var = (lp40) this.e;
                euw euwVar = new euw(lp40Var.e, lp40Var.f.b);
                synchronized (((lp40) this.e).a) {
                    try {
                        kdw kdwVar = g470.A.k;
                        kdw.n(((lp40) this.e).h, euwVar);
                    } catch (IllegalArgumentException e) {
                        zvz.X("Cannot config CSI reporter.", e);
                    }
                    break;
                }
                return;
            case 1:
                try {
                    zB = nw.b((Context) this.e);
                    break;
                } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e2) {
                    zvz.U("Fail to get isAdIdFakeForDebugLogging", e2);
                }
                synchronized (mt60.b) {
                    mt60.c = true;
                    mt60.d = zB;
                    break;
                }
                zvz.W("Update ad debug logging enablement as " + zB);
                return;
            default:
                eu30 eu30Var = (eu30) this.e;
                Bitmap bitmap = (Bitmap) g470.A.u.a.get(Integer.valueOf(eu30Var.d.p.g));
                if (bitmap != null) {
                    zzl zzlVar = eu30Var.d.p;
                    boolean z = zzlVar.e;
                    float f = zzlVar.f;
                    Activity activity = eu30Var.c;
                    if (z && f > 0.0f && f <= 25.0f) {
                        try {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                            RenderScript renderScriptCreate = RenderScript.create(activity);
                            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                            scriptIntrinsicBlurCreate.setRadius(f);
                            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                            bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapCreateBitmap);
                        } catch (RuntimeException unused) {
                            bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                        }
                        break;
                    } else {
                        bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                    }
                    m170.l.post(new z250(this, bitmapDrawable, (byte) 14));
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp40(Object obj, byte b) {
        super((byte) 18);
        this.d = b;
        this.e = obj;
    }
}
