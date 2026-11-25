package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qsx extends tsx {
    public final /* synthetic */ byte e = 1;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsx(q0e q0eVar, String str) {
        super(q0eVar, str);
        q0eVar.getClass();
        str.getClass();
        this.f = q0eVar.c(str);
    }

    @Override // defpackage.ufu
    public boolean C0() {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).C0();
            default:
                return super.C0();
        }
    }

    @Override // defpackage.ufu
    public final void I(int i, String str) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                str.getClass();
                ((rsx) obj).I(i, str);
                return;
            case 1:
                str.getClass();
                a();
                ((y0e) obj).r0(i, str);
                return;
            default:
                str.getClass();
                a();
                szi.a0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public final String Q0(int i) {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).Q0(i);
            case 1:
                a();
                szi.a0(21, "no row");
                throw null;
            default:
                a();
                szi.a0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public int a1() {
        switch (this.e) {
            case 0:
                return (int) ((rsx) this.f).getLong(0);
            default:
                return super.a1();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((rsx) obj).close();
                break;
            case 1:
                ((y0e) obj).close();
                this.d = true;
                break;
            default:
                this.d = true;
                break;
        }
    }

    @Override // defpackage.ufu
    public final void d0(byte[] bArr) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((rsx) obj).d0(bArr);
                return;
            case 1:
                a();
                ((y0e) obj).G0(10, bArr);
                return;
            default:
                a();
                szi.a0(25, "column index out of range");
                throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    @Override // defpackage.ufu
    public final boolean g1() throws IllegalAccessException, InvocationTargetException {
        byte b = this.e;
        q0e q0eVar = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                rsx rsxVar = (rsx) obj;
                boolean zG1 = rsxVar.g1();
                if (rsxVar.Q0(0).equalsIgnoreCase("wal")) {
                    q0eVar.b.enableWriteAheadLogging();
                } else {
                    q0eVar.b.disableWriteAheadLogging();
                }
                return zG1;
            case 1:
                a();
                ((y0e) obj).a();
                return false;
            default:
                int i = ssx.a[((psx) obj).ordinal()];
                if (i == 1) {
                    q0eVar.w();
                    q0eVar.f();
                } else if (i == 2) {
                    q0eVar.f();
                } else if (i == 3) {
                    q0eVar.a();
                } else if (i == 4) {
                    q0eVar.b();
                } else if (i == 5) {
                    SQLiteDatabase sQLiteDatabase = q0eVar.b;
                    xvh xvhVar = q0e.f;
                    if (((Method) xvhVar.getValue()) != null) {
                        xvh xvhVar2 = q0e.e;
                        if (((Method) xvhVar2.getValue()) != null) {
                            Method method = (Method) xvhVar.getValue();
                            method.getClass();
                            Method method2 = (Method) xvhVar2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(sQLiteDatabase, null);
                            if (objInvoke != null) {
                                method.invoke(objInvoke, 0, null, 0, null);
                            } else {
                                k530.f("Required value was null.");
                            }
                        } else {
                            q0eVar.a();
                        }
                    } else {
                        q0eVar.a();
                    }
                } else {
                    k530.a();
                }
                return false;
        }
    }

    @Override // defpackage.ufu
    public final byte[] getBlob(int i) {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).getBlob(i);
            case 1:
                a();
                szi.a0(21, "no row");
                throw null;
            default:
                a();
                szi.a0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public final int getColumnCount() {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).getColumnCount();
            case 1:
                a();
                return 0;
            default:
                a();
                return 0;
        }
    }

    @Override // defpackage.ufu
    public final String getColumnName(int i) {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).getColumnName(i);
            case 1:
                a();
                szi.a0(21, "no row");
                throw null;
            default:
                a();
                szi.a0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public final double getDouble(int i) {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).getDouble(i);
            case 1:
                a();
                szi.a0(21, "no row");
                throw null;
            default:
                a();
                szi.a0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public final long getLong(int i) {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).getLong(i);
            case 1:
                a();
                szi.a0(21, "no row");
                throw null;
            default:
                a();
                szi.a0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public final boolean isNull(int i) {
        switch (this.e) {
            case 0:
                return ((rsx) this.f).isNull(i);
            case 1:
                a();
                szi.a0(21, "no row");
                throw null;
            default:
                a();
                szi.a0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public final void p(int i, long j) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((rsx) obj).p(i, j);
                return;
            case 1:
                a();
                ((y0e) obj).p(i, j);
                return;
            default:
                a();
                szi.a0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.tsx, defpackage.ufu
    public void reset() {
        switch (this.e) {
            case 0:
                ((rsx) this.f).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // defpackage.ufu
    public final void s(double d, int i) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((rsx) obj).s(d, i);
                return;
            case 1:
                a();
                ((y0e) obj).s(d, i);
                return;
            default:
                a();
                szi.a0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.ufu
    public final void t(int i) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((rsx) obj).t(i);
                return;
            case 1:
                a();
                ((y0e) obj).t(i);
                return;
            default:
                a();
                szi.a0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.tsx, defpackage.ufu
    public void v() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((rsx) obj).v();
                break;
            case 1:
                a();
                ((y0e) obj).v();
                break;
            default:
                super.v();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsx(q0e q0eVar, String str, psx psxVar) {
        super(q0eVar, str);
        q0eVar.getClass();
        str.getClass();
        this.f = psxVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsx(q0e q0eVar, String str, rsx rsxVar) {
        super(q0eVar, str);
        q0eVar.getClass();
        str.getClass();
        this.f = rsxVar;
    }
}
