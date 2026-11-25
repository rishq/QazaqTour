package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ld5 implements vb2, la2 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ld5(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ConcurrentHashMap();
                break;
            default:
                this.b = new lb1((byte) 1);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        list.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.BOOLEAN_ARRAY, str), list);
                break;
            default:
                ((Map) obj).put(str, list);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        list.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.STRING_ARRAY, str), list);
                break;
            default:
                ((Map) obj).put(str, list);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        list.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.LONG_ARRAY, str), list);
                break;
            default:
                ((Map) obj).put(str, list);
                break;
        }
    }

    @Override // defpackage.la2
    public Map getAttributes() {
        return l3j.B(((lb1) this.b).j());
    }

    @Override // defpackage.vb2
    public final void k(double d, String str) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.DOUBLE, str), Double.valueOf(d));
                break;
            default:
                ((Map) obj).put(str, Double.valueOf(d));
                break;
        }
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.DOUBLE_ARRAY, str), arrayList);
                break;
            default:
                ((Map) obj).put(str, arrayList);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.BOOLEAN, str), Boolean.valueOf(z));
                break;
            default:
                ((Map) obj).put(str, Boolean.valueOf(z));
                break;
        }
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        str2.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.STRING, str), str2);
                break;
            default:
                ((Map) obj).put(str, str2);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        byte b = this.a;
        Object obj = this.b;
        str.getClass();
        switch (b) {
            case 0:
                ((lb1) obj).n(iwg.a(ra2.LONG, str), Long.valueOf(j));
                break;
            default:
                ((Map) obj).put(str, Long.valueOf(j));
                break;
        }
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        byte b = this.a;
        str.getClass();
        switch (b) {
            case 0:
                break;
            default:
                ((Map) this.b).put(str, bArr);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        byte b = this.a;
        str.getClass();
        switch (b) {
            case 0:
                z0v.N(this, str, kh1Var);
                break;
            default:
                ((Map) this.b).put(str, kh1Var);
                break;
        }
    }
}
