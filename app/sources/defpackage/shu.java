package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class shu extends bl20 {
    public final hz0 c;
    public final Long d;
    public final List e;
    public final mgl f;
    public final mgl g;
    public final mtk h;
    public final mgl i;
    public final mgl j;
    public final mgl k;
    public final mtk l;
    public final mgl m;
    public final mgl n;
    public final e6x o;
    public final mtk p;

    public shu(hz0 hz0Var, Long l, mjt mjtVar) {
        hz0Var.getClass();
        this.c = hz0Var;
        this.d = l;
        this.e = y9a.b;
        mgl mglVar = new mgl();
        this.f = mglVar;
        this.g = mglVar;
        final byte b = 0;
        this.h = l3j.J(mglVar, new Function1(this) { // from class: lhu
            public final /* synthetic */ shu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b2 = b;
                shu shuVar = this.c;
                Integer num = (Integer) obj;
                switch (b2) {
                    case 0:
                        List list = shuVar.e;
                        num.getClass();
                        return (jjt) list.get(num.intValue());
                    default:
                        num.getClass();
                        return Integer.valueOf(num.intValue() == shuVar.e.size() + (-1) ? R.string.save_flow_finish : R.string.save_flow_continue);
                }
            }
        });
        mgl mglVar2 = new mgl();
        this.i = mglVar2;
        mgl mglVar3 = new mgl(Boolean.TRUE);
        this.j = mglVar3;
        this.k = mglVar3;
        final byte b2 = 1;
        this.l = l3j.J(mglVar, new Function1(this) { // from class: lhu
            public final /* synthetic */ shu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                shu shuVar = this.c;
                Integer num = (Integer) obj;
                switch (b3) {
                    case 0:
                        List list = shuVar.e;
                        num.getClass();
                        return (jjt) list.get(num.intValue());
                    default:
                        num.getClass();
                        return Integer.valueOf(num.intValue() == shuVar.e.size() + (-1) ? R.string.save_flow_finish : R.string.save_flow_continue);
                }
            }
        });
        mgl mglVar4 = new mgl();
        this.m = mglVar4;
        this.n = mglVar4;
        Continuation continuation = null;
        this.o = al6.O(null);
        this.p = l3j.J(mglVar, new fmt((byte) 17));
        List<jjt> steps = mjtVar.getSteps();
        this.e = steps;
        mglVar.k(0);
        int size = steps.size();
        IntRange intRange = new IntRange(1, size, 1);
        ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
        Iterator it = intRange.iterator();
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            arrayList.add(iNextInt == size ? new yhr() : new zhr(String.valueOf(iNextInt)));
        }
        mglVar2.k(arrayList);
        uq50.O(new ced(new w8b(ued.c(new ycn(p9q.q(this.p), (byte) 29), new k1g(continuation, (Object) this, (byte) 26)), b2), new mhu(this, continuation, b), (byte) 2), a930.G(this));
    }
}
