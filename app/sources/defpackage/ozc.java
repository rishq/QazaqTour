package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ozc {
    static {
        azc azcVar = azc.All;
        apy apyVar = new apy("all");
        apy apyVar2 = new apy("all");
        t8g t8gVar = t8g.a;
        iz4.j(new bzc(azcVar, apyVar, apyVar2, t8gVar), new bzc(azc.Difficulty, new apy("difficulty"), new apy("difficulty"), t8gVar), new bzc(azc.Length, new apy("length"), new apy("length"), t8gVar));
        iz4.j("Easy", "Moderate", "0–10 mi", "Dog-friendly", "Waterfalls", "3.5+", "Forest");
    }

    public static final void a(sq1 sq1Var, int i, int i2, boolean z, Function0 function0, rk5 rk5Var, int i3) {
        uoy uoyVar = sq1Var.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-972787205);
        int i4 = i3 | (wceVar.h(sq1Var) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | (wceVar.f(i2) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024) | (wceVar.i(true) ? 16384 : 8192) | (wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            boolean zH = wceVar.h(uoyVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                mx8 mx8Var = mx8.a;
                objO0 = new s8g(bx8.D, uoyVar, c9g.b);
                wceVar.R0(objO0);
            }
            s8g s8gVar = (s8g) objO0;
            u8g u8gVar = sq1Var.d;
            cpy cpyVar = sq1Var.b;
            il4 il4Var = il4.EndIcon;
            int i5 = i4 >> 3;
            int i6 = (i5 & SyslogConstants.LOG_ALERT) | (i5 & 14) | 12607488 | ((i4 << 9) & 3670016);
            int i7 = i4 << 12;
            yg8.c(i, i2, u8gVar, cpyVar, true, uoyVar, z, function0, s8gVar, il4Var, wceVar, i6 | (234881024 & i7) | (i7 & 1879048192), 48, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new izc(sq1Var, i, i2, z, function0, i3);
        }
    }

    public static final void b(dzc dzcVar, final int i, final int i2, final boolean z, final Function0 function0, rk5 rk5Var, final int i3) {
        final dzc dzcVar2;
        int i4;
        int i5;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1079125117);
        if ((i3 & 6) == 0) {
            dzcVar2 = dzcVar;
            i4 = (wceVar2.h(dzcVar2) ? 4 : 2) | i3;
        } else {
            dzcVar2 = dzcVar;
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar2.f(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 = i2;
            i4 |= wceVar2.f(i5) ? 256 : 128;
        } else {
            i5 = i2;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar2.i(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar2.i(true) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            u8g u8gVarD = dzcVar2.d();
            u8g u8gVarC = dzcVar2.c();
            cpy label = dzcVar2.getLabel();
            boolean zB = dzcVar2.b();
            cpy cpyVarA = dzcVar2.a();
            int i6 = i4 >> 3;
            int i7 = (i6 & SyslogConstants.LOG_ALERT) | (i6 & 14) | 12582912 | ((i4 << 9) & 3670016);
            int i8 = i4 << 12;
            wceVar = wceVar2;
            yg8.c(i, i5, u8gVarD, label, zB, cpyVarA, z, function0, u8gVarC, null, wceVar, i7 | (234881024 & i8) | (i8 & 1879048192), 0, 2048);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: nzc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ozc.b(dzcVar2, i, i2, z, function0, (rk5) obj, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(tfg tfgVar, tfg tfgVar2, Function1 function1, Function1 function2, boolean z, azc azcVar, rk5 rk5Var, int i) {
        int i2;
        azc azcVar2;
        tfgVar.getClass();
        tfgVar2.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1748824826);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(tfgVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.i(true) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2 | 1572864;
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            azc azcVar3 = azc.All;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            int i4 = i3 >> 3;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new SnapshotStateList();
                wceVar.R0(objO1);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objO1;
            boolean z2 = (((i4 & 14) ^ 6) > 4 && wceVar.h(tfgVar2)) || (i4 & 6) == 4;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new mf9(tfgVar2, snapshotStateList, null, (byte) 23);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, tfgVar2, (Function2) objO2);
            int i5 = i3 & 14;
            boolean z3 = ((i3 & 3670016) == 1048576) | (i5 == 4);
            Object objO3 = wceVar.o0();
            if (z3 || objO3 == pk5Var) {
                objO3 = pqw.b(new p2a(tfgVar, azcVar3, (byte) 20));
                wceVar.R0(objO3);
            }
            w5x w5xVar = (w5x) objO3;
            boolean z4 = i5 == 4;
            Object objO4 = wceVar.o0();
            if (z4 || objO4 == pk5Var) {
                objO4 = pqw.b(new qr20(snapshotStateList, tfgVar, w5xVar, (byte) 1));
                wceVar.R0(objO4);
            }
            w5x w5xVar2 = (w5x) objO4;
            zyu zyuVarL = szr.L(wceVar);
            if (z) {
                wceVar.F0(-1285220778);
                int iIntValue = ((Number) w5xVar.getValue()).intValue() + 1;
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                List listF0 = CollectionsKt.F0(iIntValue, tfgVar);
                List listQ = CollectionsKt.Q(iIntValue, tfgVar);
                int size = listQ.size() + snapshotStateList.size() + listF0.size();
                int iG = hqwVar.g();
                int iIntValue2 = ((Number) w5xVar2.getValue()).intValue();
                zfx.b.getClass();
                o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.D, 7);
                boolean zH = wceVar.h(w5xVar2);
                Object objO5 = wceVar.o0();
                if (zH || objO5 == pk5Var) {
                    objO5 = new jzc(hqwVar, w5xVar2);
                    wceVar.R0(objO5);
                }
                cn1.f(zyuVarL, iG, iIntValue2, o7lVarJ0, null, (Function0) objO5, szr.K(389565151, wceVar, new kzc(listF0, snapshotStateList, listQ, size, function1, function2)), wceVar, 1572864);
                wceVar.w(false);
            } else {
                wceVar.F0(-1282016804);
                wceVar.w(false);
            }
            azcVar2 = azcVar3;
        } else {
            wceVar.w0();
            azcVar2 = azcVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Object) tfgVar, (Object) tfgVar2, (Object) function1, (Object) function2, z, (Object) azcVar2, i, (byte) 7);
        }
    }
}
