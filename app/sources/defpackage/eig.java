package defpackage;

import android.content.Context;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.UseTorchAsFlashQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eig implements yqw, thy, e710, x300, a350 {
    public static final eig d;
    public static final eig e;
    public final /* synthetic */ byte b;
    public boolean c;

    static {
        byte b = 0;
        d = new eig(true, b);
        e = new eig(false, b);
    }

    public eig(uzn uznVar, tzn tznVar) throws szn {
        this.b = (byte) 5;
        int i = tznVar.a;
        ByteBuffer byteBuffer = tznVar.b;
        ln1.w(i == 6 || i == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        xb4 xb4Var = new xb4(bArr, iMin, (byte) 1);
        if (uznVar.a) {
            throw new szn();
        }
        if (xb4Var.f()) {
            this.c = false;
            return;
        }
        int iG = xb4Var.g(2);
        boolean zF = xb4Var.f();
        if (uznVar.b) {
            throw new szn();
        }
        if (!zF) {
            this.c = true;
            return;
        }
        boolean zF2 = (iG == 3 || iG == 0) ? true : xb4Var.f();
        xb4Var.n();
        if (!uznVar.d) {
            throw new szn();
        }
        if (xb4Var.f()) {
            if (!uznVar.e) {
                throw new szn();
            }
            xb4Var.n();
        }
        if (uznVar.c) {
            throw new szn();
        }
        if (iG != 3) {
            xb4Var.n();
        }
        xb4Var.o(uznVar.f);
        if (iG != 2 && iG != 0 && !zF2) {
            xb4Var.o(3);
        }
        this.c = ((iG == 3 || iG == 0) ? 255 : xb4Var.g(8)) != 0;
    }

    public static y74 b(y74 y74Var) {
        vz3 vz3Var = new vz3();
        vz3Var.a = y74Var.c;
        Iterator it = Collections.unmodifiableList(y74Var.a).iterator();
        while (it.hasNext()) {
            vz3Var.d((bt8) it.next());
        }
        vz3Var.c(y74Var.b);
        zgl zglVarJ = zgl.j();
        zglVarJ.n(d04.n0(CaptureRequest.FLASH_MODE), 0);
        vz3Var.c(new d04(ebo.i(zglVarJ), (byte) 11));
        return vz3Var.e();
    }

    @Override // defpackage.x300
    public tfg F(w100 w100Var) {
        boolean z = this.c;
        vei veiVarB = a.b();
        boolean z2 = w100Var.a;
        hel helVar = w100Var.c;
        boolean z3 = w100Var.b;
        if (z2) {
            veiVarB.add(y000.a);
        } else {
            veiVarB.add(z000.a);
        }
        veiVarB.add(g100.a);
        y29 y29Var = zfx.b;
        y29Var.getClass();
        veiVarB.add(new o100(y29.G));
        veiVarB.add(q100.a);
        boolean z4 = w100Var.d;
        boolean z5 = w100Var.g;
        a100 a100Var = a100.a;
        if (z4) {
            veiVarB.add(a100Var);
        } else {
            if (z5) {
                veiVarB.add(a100Var);
            }
            veiVarB.add(u100.a);
        }
        if (helVar instanceof ydl) {
            veiVarB.add(u000.a);
        }
        veiVarB.add(b100.a);
        veiVarB.add(new i000(0, y29.H));
        veiVarB.add(p100.a);
        if (z && !z3) {
            veiVarB.add(l100.a);
        }
        y29Var.getClass();
        r2j.z(veiVarB, !z3, 0.0f, y29.C, 0.0f, o000.a);
        if (w100Var.e && !z3) {
            veiVarB.add(new o100(y29.E));
            veiVarB.add(j000.a);
        }
        boolean z6 = helVar instanceof gel;
        x000 x000Var = x000.a;
        if (z6) {
            veiVarB.addAll(iz4.l(x000Var, f100.a));
        }
        ArrayList arrayListL = iz4.l(x000Var, e100.a);
        arrayListL.add(x000Var);
        veiVarB.addAll(arrayListL);
        if (z && !z3) {
            veiVarB.add(k000.a);
        }
        veiVarB.add(new i000(1));
        veiVarB.addAll(iz4.l(x000Var, n100.a));
        return isg.c0(a.a(veiVarB));
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H(d6e.p("isSaved_", this.c));
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        w250 w250Var = (w250) obj;
        switch (this.b) {
            case 16:
                w250Var.C0(this.c);
                break;
            default:
                w250Var.J0(this.c);
                break;
        }
    }

    public Context c(Context context) {
        context.getClass();
        v2y v2yVar = b8j.a;
        this.c = new File(context.getFilesDir(), "localizationoverride.flg").exists();
        return b8j.b(context);
    }

    public boolean d() {
        return this.c;
    }

    public boolean e(ArrayList arrayList, boolean z) {
        if (!this.c || !z) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public void f(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
    }

    public boolean g(ArrayList arrayList, boolean z) {
        if (!this.c || !z) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
            if (iIntValue == 2 || iIntValue == 3) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.thy
    public String getName() {
        return "CardSaveButton";
    }

    public synchronized void h() {
        boolean z = false;
        while (!this.c) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean i() {
        if (this.c) {
            return false;
        }
        this.c = true;
        notifyAll();
        return true;
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        d26 d26Var = (d26) obj;
        ue3Var.getClass();
        d26Var.getClass();
        return (this.c || d26Var.isLoading()) ? false : ue3Var.b(d26Var.getConnection().getUser().getRemoteId()) ? b710.a : c710.a;
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return u.m("}", new StringBuilder("IncorrectFragmentation{expected="), !this.c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ eig(boolean z, byte b) {
        this.b = b;
        this.c = z;
    }

    public eig(jkh jkhVar, byte b) {
        this.b = b;
        switch (b) {
            case 11:
                this.c = jkhVar.c(UseTorchAsFlashQuirk.class);
                break;
            default:
                this.c = jkhVar.c(Preview3AThreadCrashQuirk.class);
                break;
        }
    }

    public eig(byte b) {
        this.b = b;
        switch (b) {
            case 9:
                this.c = jb9.a.d(SurfaceOrderQuirk.class) != null;
                break;
            case 10:
                this.c = lb9.a.d(TorchIsClosedAfterImageCapturingQuirk.class) != null;
                break;
            default:
                this.c = ((StillCaptureFlashStopRepeatingQuirk) lb9.a.d(StillCaptureFlashStopRepeatingQuirk.class)) != null;
                break;
        }
    }

    public eig(Context context, Looper looper) {
        this.b = HttpConstants.CR;
        new xpu(context.getApplicationContext());
        new n3y(new Handler(looper, null));
        new n3y(new Handler(Looper.getMainLooper(), null));
    }

    public /* synthetic */ eig(byte b, boolean z) {
        this.b = b;
    }
}
