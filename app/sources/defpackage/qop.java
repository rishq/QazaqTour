package defpackage;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qop implements dnv {
    public static final qop d;
    public static final qop e;
    public final boolean b;
    public boolean c;

    static {
        boolean z = false;
        d = new qop(z, z);
        boolean z2 = true;
        e = new qop(z2, z2);
    }

    public qop(jkh jkhVar, byte b) {
        boolean z = true;
        switch (b) {
            case 4:
                this.c = false;
                this.b = jkhVar.d(AutoFlashUnderExposedQuirk.class) != null;
                break;
            case 5:
            default:
                this.b = jkhVar.c(ImageCaptureFailWithAutoFlashQuirk.class);
                this.c = lb9.a.d(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
                break;
            case 6:
                Iterator it = jkhVar.e(CaptureIntentPreviewQuirk.class).iterator();
                while (it.hasNext()) {
                    if (((CaptureIntentPreviewQuirk) it.next()).a()) {
                        this.b = z;
                        this.c = jkhVar.c(ImageCaptureFailedForVideoSnapshotQuirk.class);
                        break;
                    }
                }
                z = false;
                this.b = z;
                this.c = jkhVar.c(ImageCaptureFailedForVideoSnapshotQuirk.class);
                break;
        }
    }

    public void a(ob2 ob2Var) {
        if (ob2Var == null || this.c) {
            return;
        }
        for (int i = 0; i < ob2Var.b; i++) {
            String[] strArr = ob2Var.c;
            strArr[i] = syi.K(strArr[i]);
        }
    }

    @Override // defpackage.dnv
    public void b(ceh cehVar, ceh cehVar2, egh eghVar) {
        al6 al6VarB = eghVar.getDescriptor().b();
        if ((al6VarB instanceof wuq) || Intrinsics.f(al6VarB, jmv.u)) {
            s4f.d("Serializer for ", cehVar2.A(), " can't be registered as a subclass for polymorphic serialization because its kind ", al6VarB, " is not concrete. To work with multiple hierarchies, register it as a base class.");
            return;
        }
        if (!this.b && this.c) {
            if (Intrinsics.f(al6VarB, aex.v) || Intrinsics.f(al6VarB, aex.w) || (al6VarB instanceof e5r) || (al6VarB instanceof kmv)) {
                s4f.d("Serializer for ", cehVar2.A(), " of kind ", al6VarB, " cannot be serialized polymorphically with class discriminator.");
            }
        }
    }

    @Override // defpackage.dnv
    public void c(ceh cehVar, Function1 function1) {
        function1.getClass();
    }

    @Override // defpackage.dnv
    public void e(ceh cehVar, Function1 function1) {
        cehVar.getClass();
        function1.getClass();
    }

    @Override // defpackage.dnv
    public void f(ceh cehVar, Function1 function1) {
        function1.getClass();
    }

    public qop(b9h b9hVar) {
        this.b = b9hVar.h;
        this.c = b9hVar.l != in4.NONE;
    }

    public /* synthetic */ qop(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }
}
