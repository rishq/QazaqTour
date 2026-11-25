package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ph5 implements f4e {
    @Override // defpackage.f4e
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        int i;
        o7l o7lVar = (o7l) obj;
        String str = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ij6 ij6Var = (ij6) obj4;
        y3e y3eVar = (y3e) obj5;
        Function0 function0 = (Function0) obj6;
        rk5 rk5Var = (rk5) obj7;
        int iIntValue = ((Integer) obj8).intValue();
        if ((iIntValue & 6) == 0) {
            i = (((wce) rk5Var).h(o7lVar) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= ((wce) rk5Var).h(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= ((wce) rk5Var).i(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= ((wce) rk5Var).h(ij6Var) ? 2048 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i |= ((wce) rk5Var).j(y3eVar) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i |= ((wce) rk5Var).j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (599187 & i) != 599186)) {
            lj6.c(str, zBooleanValue, ij6Var, o7lVar, y3eVar, function0, wceVar, ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i) | (i & 458752));
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
