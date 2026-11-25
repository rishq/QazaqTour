package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class osd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl20 b;

    public /* synthetic */ osd(bl20 bl20Var, byte b) {
        this.a = b;
        this.b = bl20Var;
    }

    public final void a(String str, u8v u8vVar) {
        Object value;
        byte b = this.a;
        bl20 bl20Var = this.b;
        switch (b) {
            case 0:
                ztd ztdVar = (ztd) bl20Var;
                str.getClass();
                if (u8vVar != null) {
                    ztdVar.getClass();
                    urd urdVar = ztdVar.e;
                    urdVar.getClass();
                    u8vVar.getClass();
                    hz0 hz0Var = urdVar.b;
                    String strA = u8vVar.a();
                    Long lC = u8vVar.c();
                    String strD = u8vVar.d();
                    List listB = u8vVar.b();
                    r8v r8vVar = u8vVar instanceof r8v ? (r8v) u8vVar : null;
                    Long l = r8vVar != null ? r8vVar.e : null;
                    s8v s8vVar = u8vVar instanceof s8v ? (s8v) u8vVar : null;
                    hz0Var.b(new esd(strD, l, s8vVar != null ? s8vVar.e : null, listB, lC, strA));
                }
                ztdVar.B6(new etd(str));
                break;
            default:
                rwk rwkVar = (rwk) bl20Var;
                str.getClass();
                if (u8vVar != null) {
                    rwkVar.getClass();
                    rwkVar.d.getClass();
                }
                rwkVar.getClass();
                str.getClass();
                vl40 vl40Var = rwkVar.c;
                vl40Var.getClass();
                e6x e6xVar = (e6x) vl40Var.k;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, nuv.g(new a9v(str), (Set) value)));
                break;
        }
    }
}
