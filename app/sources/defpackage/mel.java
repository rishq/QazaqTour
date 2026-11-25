package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mel implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ int d;
    public final /* synthetic */ b9f e;

    public /* synthetic */ mel(List list, b9f b9fVar, int i, byte b) {
        this.b = b;
        this.c = list;
        this.e = b9fVar;
        this.d = i;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.b;
        List list = this.c;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    int i3 = i & 126;
                    yob.b bVar = (yob.b) list.get(iIntValue);
                    wceVar.F0(238594619);
                    bVar.getClass();
                    Long l = bVar.b;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    String str = bVar.e;
                    String str2 = str == null ? "" : str;
                    String str3 = bVar.h;
                    String str4 = str3 == null ? "" : str3;
                    String str5 = bVar.f;
                    cvt.i(new g9f(jLongValue, str2, str4, str5 == null ? "" : str5), this.e, iIntValue, this.d, null, wceVar, (i3 << 3) & 896);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(exhVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    g9f g9fVar = (g9f) list.get(iIntValue3);
                    wceVar2.F0(1428138518);
                    cvt.i(g9fVar, (yi7) this.e, iIntValue3, this.d, null, wceVar2, ((i2 & 126) << 3) & 896);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
