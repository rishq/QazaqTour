package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kzc implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ List c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ b4e h;

    public /* synthetic */ kzc(int i, gh5 gh5Var, o7l o7lVar, uhl uhlVar, List list, Function1 function1) {
        this.c = list;
        this.d = function1;
        this.f = o7lVar;
        this.g = uhlVar;
        this.h = gh5Var;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object, lzc] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, mf9] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [kotlin.coroutines.Continuation, ux9] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object, lzc] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        byte b2 = 4;
        pk5 pk5Var = qk5.a;
        b4e b4eVar = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        final Function1 function1 = this.d;
        int i = 0;
        switch (b) {
            case 0:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj4;
                List list = (List) obj5;
                final Function1 function2 = (Function1) b4eVar;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).i(zBooleanValue) ? (byte) 4 : (byte) 2;
                }
                ?? r1 = (wce) rk5Var;
                if (r1.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    r1.F0(709957250);
                    final List list2 = this.c;
                    Iterator it = list2.iterator();
                    int i2 = 0;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        int i3 = this.e;
                        ?? r13 = 0;
                        if (zHasNext) {
                            Object next = it.next();
                            int i4 = i2 + 1;
                            if (i2 < 0) {
                                iz4.p();
                                throw null;
                            }
                            final dzc dzcVar = (dzc) next;
                            boolean zH = r1.h(function1) | r1.h(dzcVar);
                            ?? O0 = r1.o0();
                            if (zH || O0 == pk5Var) {
                                final byte b3 = i == true ? (byte) 1 : (byte) 0;
                                O0 = new Function0() { // from class: lzc
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b3) {
                                            case 0:
                                                function1.invoke(dzcVar);
                                                break;
                                            default:
                                                function1.invoke(dzcVar);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                r1.R0(O0);
                            }
                            ozc.b(dzcVar, i2, i3, zBooleanValue, (Function0) O0, r1, (iIntValue << 9) & 7168);
                            i2 = i4;
                        } else {
                            int i5 = i3;
                            boolean z = zBooleanValue;
                            r1.w(false);
                            r1.F0(709970844);
                            ListIterator listIterator = snapshotStateList.listIterator();
                            int i6 = 0;
                            while (true) {
                                uei ueiVar = (uei) listIterator;
                                if (ueiVar.hasNext()) {
                                    Object next2 = ueiVar.next();
                                    int i7 = i6 + 1;
                                    if (i6 < 0) {
                                        ?? r2 = r13;
                                        iz4.p();
                                        throw r2;
                                    }
                                    final yb1 yb1Var = (yb1) next2;
                                    String str = yb1Var.a;
                                    zhl zhlVar = yb1Var.c;
                                    r1.A0(124936231, str);
                                    Object value = ((nqw) zhlVar.d).getValue();
                                    Object value2 = ((nqw) zhlVar.e).getValue();
                                    boolean zJ = r1.j(yb1Var) | r1.h(snapshotStateList);
                                    ?? O1 = r1.o0();
                                    if (zJ || O1 == pk5Var) {
                                        O1 = new mf9(yb1Var, snapshotStateList, r13, (byte) 22);
                                        r1.R0(O1);
                                    }
                                    isg.m(value, value2, (Function2) O1, r1);
                                    ListIterator listIterator2 = listIterator;
                                    ipa ipaVarA = bpa.b(uq50.o0(300, 0, r13, 6), 14).a(bpa.f(uq50.o0(300, 0, r13, 6), 2));
                                    w1b w1bVarA = bpa.i(uq50.o0(300, 0, r13, 6), 14).a(bpa.g(uq50.o0(300, 0, r13, 6), 2));
                                    ?? r11 = r13;
                                    final int i8 = i6;
                                    final int i9 = i5;
                                    final boolean z2 = z;
                                    j740.d(zhlVar, null, ipaVarA, w1bVarA, null, szr.K(179335132, r1, new y3e() { // from class: mzc
                                        @Override // defpackage.y3e
                                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                            rk5 rk5Var2 = (rk5) obj7;
                                            int iIntValue2 = ((Integer) obj8).intValue();
                                            ((od1) obj6).getClass();
                                            wce wceVar = (wce) rk5Var2;
                                            if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                yb1 yb1Var2 = yb1Var;
                                                sq1 sq1Var = yb1Var2.b;
                                                int size = list2.size() + i8;
                                                Function1 function3 = function2;
                                                boolean zH2 = wceVar.h(function3) | wceVar.j(yb1Var2);
                                                Object objO0 = wceVar.o0();
                                                if (zH2 || objO0 == qk5.a) {
                                                    objO0 = new p2a(function3, yb1Var2, (byte) 21);
                                                    wceVar.R0(objO0);
                                                }
                                                ozc.a(sq1Var, size, i9, z2, (Function0) objO0, wceVar, 0);
                                            } else {
                                                wceVar.w0();
                                            }
                                            return Unit.a;
                                        }
                                    }), r1, 200064, 18);
                                    r1.w(false);
                                    listIterator = listIterator2;
                                    r13 = r11;
                                    i = 0;
                                    i5 = i9;
                                    z = z2;
                                    i6 = i7;
                                } else {
                                    ?? r3 = r13;
                                    int i10 = i5;
                                    boolean z3 = z;
                                    r1.w(i == true ? 1 : 0);
                                    for (Object obj6 : list) {
                                        int i11 = i + 1;
                                        if (i < 0) {
                                            iz4.p();
                                            throw r3;
                                        }
                                        final dzc dzcVar2 = (dzc) obj6;
                                        int size = snapshotStateList.size() + list2.size() + i;
                                        boolean zH2 = r1.h(function1) | r1.h(dzcVar2);
                                        ?? O2 = r1.o0();
                                        if (zH2 || O2 == pk5Var) {
                                            final byte b4 = 1;
                                            O2 = new Function0() { // from class: lzc
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    switch (b4) {
                                                        case 0:
                                                            function1.invoke(dzcVar2);
                                                            break;
                                                        default:
                                                            function1.invoke(dzcVar2);
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            r1.R0(O2);
                                        }
                                        ozc.b(dzcVar2, size, i10, z3, (Function0) O2, r1, (iIntValue << 9) & 7168);
                                        i = i11;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    r1.w0();
                }
                return Unit.a;
            default:
                o7l o7lVar = (o7l) obj5;
                uhl uhlVar = (uhl) obj4;
                gh5 gh5Var = (gh5) b4eVar;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var2;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (Object obj7 : this.c) {
                        boolean zH3 = wceVar.h(function1) | wceVar.j(obj7);
                        Object objO0 = wceVar.o0();
                        if (zH3 || objO0 == pk5Var) {
                            objO0 = new wrr(function1, obj7, uhlVar, (byte) 19);
                            wceVar.R0(objO0);
                        }
                        k71.b((Function0) objO0, o7lVar, false, null, null, szr.K(-1676852723, wceVar, new bw9(obj7, gh5Var, this.e, b2)), wceVar, 196608, 28);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ kzc(List list, SnapshotStateList snapshotStateList, List list2, int i, Function1 function1, Function1 function2) {
        this.c = list;
        this.g = snapshotStateList;
        this.f = list2;
        this.e = i;
        this.d = function1;
        this.h = function2;
    }
}
