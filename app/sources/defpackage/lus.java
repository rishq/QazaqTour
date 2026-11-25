package defpackage;

import android.view.MotionEvent;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lus implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ lus(mcu mcuVar) {
        this.b = (byte) 8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = false;
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                mbj.x((rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj).intValue();
                uws uwsVar = (uws) obj2;
                uwsVar.getClass();
                return Long.valueOf(uwsVar.k);
            case 2:
                ((Integer) obj2).getClass();
                iyi.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                List list = (List) obj;
                List list2 = (List) obj2;
                list.getClass();
                list2.getClass();
                List list3 = list;
                List list4 = list2;
                ArrayList arrayList = new ArrayList(jz4.q(10, list4));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(new nt((Long) null, (String) it.next(), z, 12));
                }
                return iym.N(CollectionsKt.s0(list3, arrayList), true);
            case 4:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bx9 bx9Var = biw.a;
                    jy9.G.F(phw.g(phw.e(l7l.b, 1.0f), sjt.b), sjt.a.m573getRadiusD9Ej5fM(), false, wceVar, 0, 4);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                uhj.m((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                emt emtVar = (emt) obj;
                emtVar.getClass();
                ((emt) obj2).getClass();
                return Long.valueOf(emtVar.a.a);
            case 7:
                ((Integer) obj2).getClass();
                z7j.m((rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                Throwable th = (Throwable) obj2;
                if (obj == null && th == null) {
                    Unit unit = Unit.a;
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                x2j.e((rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                a3j.d((rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                f6j.k((rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                kfq kfqVar = (kfq) obj2;
                Boolean boolValueOf = Boolean.valueOf(kfqVar.a);
                fzq fzqVar = itu.a;
                return iz4.f(boolValueOf, itu.a(new f9a(kfqVar.b), ml6.f, (dju) obj));
            case 13:
                return Integer.valueOf(((f9a) obj2).a);
            case 14:
                return Integer.valueOf(((r9i) obj2).a);
            case 15:
                nny nnyVar = (nny) obj2;
                return iz4.f(itu.a(new mny(nnyVar.a), ml6.i, (dju) obj), Boolean.valueOf(nnyVar.b));
            case 16:
                return Integer.valueOf(((mny) obj2).a);
            case 17:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case 18:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case 19:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case 20:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case 21:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case 22:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case 23:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case 24:
                ((MotionEvent) obj).getClass();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                int iIntValue2 = ((Integer) obj).intValue();
                l7v l7vVar = (l7v) obj2;
                l7vVar.getClass();
                if (l7vVar instanceof k7v) {
                    return "tripAssistantEntryPoint";
                }
                return iIntValue2 + ServerSentEventKt.COLON + l7vVar.hashCode();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                mbj.H((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Long.valueOf(((ugv) obj2).d.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Map) obj).getClass();
                ((f7w) obj2).getClass();
                return Unit.a;
            default:
                ((Map) obj).getClass();
                ((f7w) obj2).getClass();
                return Unit.a;
        }
    }

    public /* synthetic */ lus(int i, byte b) {
        this.b = b;
    }

    public /* synthetic */ lus(byte b) {
        this.b = b;
    }
}
