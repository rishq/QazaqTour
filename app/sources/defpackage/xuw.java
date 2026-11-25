package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xuw implements zuw, vb2, la2 {
    public final /* synthetic */ byte a;
    public final auw b;
    public final Object c;

    public /* synthetic */ xuw(auw auwVar, Object obj, byte b) {
        this.a = b;
        this.b = auwVar;
        this.c = obj;
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                list.getClass();
                ((ld5) obj).B(str, list);
                break;
            default:
                str.getClass();
                list.getClass();
                ((ub2) obj).B(str, list);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                list.getClass();
                ((ld5) obj).D(str, list);
                break;
            default:
                str.getClass();
                list.getClass();
                ((ub2) obj).D(str, list);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                list.getClass();
                ((ld5) obj).F(str, list);
                break;
            default:
                str.getClass();
                list.getClass();
                ((ub2) obj).F(str, list);
                break;
        }
    }

    @Override // defpackage.zuw
    public final auw a() {
        byte b = this.a;
        return this.b;
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((ld5) obj).getAttributes();
            default:
                return sjk.m(((ub2) obj).c);
        }
    }

    @Override // defpackage.vb2
    public final void k(double d, String str) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                ((ld5) obj).k(d, str);
                break;
            default:
                str.getClass();
                ((ub2) obj).k(d, str);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                ((ld5) obj).l(str, arrayList);
                break;
            default:
                str.getClass();
                ((ub2) obj).l(str, arrayList);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                ((ld5) obj).p(str, z);
                break;
            default:
                str.getClass();
                ((ub2) obj).p(str, z);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                str2.getClass();
                ((ld5) obj).s(str, str2);
                break;
            default:
                str.getClass();
                str2.getClass();
                ((ub2) obj).s(str, str2);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                ((ld5) obj).u(j, str);
                break;
            default:
                str.getClass();
                ((ub2) obj).u(j, str);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        switch (this.a) {
            case 0:
                str.getClass();
                break;
            default:
                str.getClass();
                ((ub2) this.c).x(str, bArr);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                str.getClass();
                z0v.N((ld5) obj, str, kh1Var);
                break;
            default:
                str.getClass();
                ((ub2) obj).z(str, kh1Var);
                break;
        }
    }
}
