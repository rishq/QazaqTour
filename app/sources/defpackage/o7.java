package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.view.MenuItem;
import com.alltrails.alltrails.R;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.AEADBadTagException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o7 {
    public Object a;
    public Object b;

    public o7(byte b) {
        switch (b) {
            case 5:
                bpy bpyVar = new bpy(R.string.observation_logbook_welcome_title);
                bpy bpyVar2 = new bpy(R.string.observation_logbook_welcome_subtitle);
                this.a = bpyVar;
                this.b = bpyVar2;
                break;
            case 8:
                sp40 sp40Var = new sp40();
                this.a = sp40Var;
                byte b2 = 0;
                this.b = new AtomicInteger(0);
                vp40 vp40Var = new vp40(this, b2);
                sp40Var.k(new d660(sp40Var, vp40Var, b2), qp40.g);
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public byte[] A(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            vf30.h("ciphertext too short");
            return null;
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((ca60) this.b).b(0, bArr).get(bArr4);
            int length = bArr2.length;
            int i = length & 15;
            int i2 = i == 0 ? length : (length + 16) - i;
            int iRemaining = byteBuffer.remaining();
            int i3 = iRemaining % 16;
            int i4 = (i3 == 0 ? iRemaining : (iRemaining + 16) - i3) + i2;
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(i4 + 16).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(bArr2);
            byteBufferOrder.position(i2);
            byteBufferOrder.put(byteBuffer);
            byteBufferOrder.position(i4);
            byteBufferOrder.putLong(length);
            byteBufferOrder.putLong(iRemaining);
            if (!MessageDigest.isEqual(kj50.b(bArr4, byteBufferOrder.array()), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            ca60 ca60Var = (ca60) this.a;
            ca60Var.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            if (bArr.length != ca60Var.a()) {
                throw new GeneralSecurityException(fbu.f(ca60Var.a(), "The nonce length (in bytes) must be "));
            }
            int iRemaining2 = byteBuffer.remaining();
            int i5 = iRemaining2 / 64;
            for (int i6 = 0; i6 < i5 + 1; i6++) {
                ByteBuffer byteBufferB = ca60Var.b((ca60Var.b ? 1 : 0) + i6, bArr);
                if (i6 == i5) {
                    ol50.b(byteBufferAllocate, byteBuffer, byteBufferB, iRemaining2 % 64);
                } else {
                    ol50.b(byteBufferAllocate, byteBuffer, byteBufferB, 64);
                }
            }
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public void B() {
        ((sp40) this.a).b(new Exception());
    }

    public void C(String str, Throwable th) {
        ((sp40) this.a).b(th);
        if (((Boolean) qb40.d.c.a(xa40.s7)).booleanValue()) {
            g470.A.g.g(str, th);
        }
    }

    public void D(up40 up40Var, tp40 tp40Var) {
        ne20 ne20Var = new ne20(up40Var, tp40Var, HttpConstants.CR);
        sp40 sp40Var = (sp40) this.a;
        sp40Var.k(new d660(sp40Var, ne20Var, (byte) 0), qp40.g);
    }

    public void c() {
        fl1 fl1Var = (fl1) this.a;
        if (fl1Var != null) {
            try {
                ((il1) this.b).l.unregisterReceiver(fl1Var);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int[] e(int i);

    public ufx f() {
        return (ufx) this.a;
    }

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof hsx)) {
            return menuItem;
        }
        hsx hsxVar = (hsx) menuItem;
        obw obwVar = (obw) this.b;
        if (obwVar == null) {
            obwVar = new obw(0);
            this.b = obwVar;
        }
        MenuItem menuItem2 = (MenuItem) obwVar.get(hsxVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        vzk vzkVar = new vzk((Context) this.a, hsxVar);
        ((obw) this.b).put(hsxVar, vzkVar);
        return vzkVar;
    }

    public i1r h() {
        return null;
    }

    public z4r i() {
        return igj.d;
    }

    public int[] j(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public abstract Object k(IBinder iBinder);

    public Object l(Context context) throws RemoteCreator$RemoteCreatorException {
        Context contextCreatePackageContext;
        Object obj = this.b;
        if (obj != null) {
            return obj;
        }
        cn1.x(context);
        AtomicBoolean atomicBoolean = p1f.a;
        try {
            contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            contextCreatePackageContext = null;
        }
        if (contextCreatePackageContext == null) {
            throw new RemoteCreator$RemoteCreatorException("Could not get remote context.");
        }
        try {
            Object objK = k((IBinder) contextCreatePackageContext.getClassLoader().loadClass((String) this.a).newInstance());
            this.b = objK;
            return objK;
        } catch (ClassNotFoundException e) {
            throw new RemoteCreator$RemoteCreatorException("Could not load creator class.", e);
        } catch (IllegalAccessException e2) {
            throw new RemoteCreator$RemoteCreatorException("Could not access creator.", e2);
        } catch (InstantiationException e3) {
            throw new RemoteCreator$RemoteCreatorException("Could not instantiate creator.", e3);
        }
    }

    public o7v m() {
        return null;
    }

    public ufx n() {
        return (ufx) this.b;
    }

    public String o() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        Intrinsics.l(ContentType.Text.TYPE);
        throw null;
    }

    public void p(String str) {
        this.a = str;
    }

    public boolean q() {
        return ((qx2) this.a).b && ((px2) this.b).e;
    }

    public abstract void s();

    public abstract void v();

    public abstract int[] w(int i);

    public void x(boolean z) {
        ((qx2) this.a).f(z);
        ((px2) this.b).g(z);
    }

    public void y() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        fl1 fl1Var = (fl1) this.a;
        if (fl1Var == null) {
            fl1Var = new fl1(this, (byte) 0);
            this.a = fl1Var;
        }
        ((il1) this.b).l.registerReceiver(fl1Var, intentFilterD);
    }

    public abstract ca60 z(int i, byte[] bArr);

    public void r() {
    }

    public void u() {
    }

    public void t(ox2 ox2Var) {
    }

    public /* synthetic */ o7(Object obj) {
        this.a = obj;
    }

    public /* synthetic */ o7(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public o7(dvl dvlVar) {
        this.a = new qx2(this);
        this.b = new px2(this, dvlVar);
    }

    public o7(ne20 ne20Var, mp60 mp60Var) {
        this.b = ne20Var;
        this.a = mp60Var;
    }

    public o7(il1 il1Var) {
        this.b = il1Var;
    }
}
