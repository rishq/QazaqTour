package defpackage;

import android.media.MediaCodec;
import android.util.Size;
import androidx.media3.common.a;
import com.braze.models.cards.Card;
import com.braze.ui.BrazeFeedFragment;
import com.braze.ui.contentcards.handlers.DefaultContentCardsUpdateHandler;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements Comparator {
    public final /* synthetic */ byte b;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2 = 1;
        switch (this.b) {
            case 0:
                jtg jtgVar = (jtg) obj;
                jtg jtgVar2 = (jtg) obj2;
                if (!qp6.a.contains(r.class)) {
                    try {
                        jtgVar2.getClass();
                        Long l = jtgVar.g;
                        if (l == null) {
                            return -1;
                        }
                        long jLongValue = l.longValue();
                        Long l2 = jtgVar2.g;
                        if (l2 == null) {
                            return 1;
                        }
                        return Intrinsics.h(l2.longValue(), jLongValue);
                    } catch (Throwable th) {
                        qp6.a(r.class, th);
                    }
                }
                return 0;
            case 1:
                return Intrinsics.g(((u5r) obj2).a ? 1 : 0, ((u5r) obj).a ? 1 : 0);
            case 2:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 3:
                return Integer.compare(((a) obj2).k, ((a) obj).k);
            case 4:
                return BrazeFeedFragment.lambda$sortFeedCards$4((Card) obj, (Card) obj2);
            case 5:
                return Integer.compare(((vb4) obj2).b, ((vb4) obj).b);
            case 6:
                jtg jtgVar3 = (jtg) obj2;
                jtgVar3.getClass();
                Long l3 = ((jtg) obj).g;
                if (l3 == null) {
                    return -1;
                }
                long jLongValue2 = l3.longValue();
                Long l4 = jtgVar3.g;
                if (l4 == null) {
                    return 1;
                }
                return Intrinsics.h(l4.longValue(), jLongValue2);
            case 7:
                return DefaultContentCardsUpdateHandler.m70handleCardUpdate$lambda0((Card) obj, (Card) obj2);
            case 8:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 9:
                return Integer.compare(((vr8) ((List) obj).get(0)).g, ((vr8) ((List) obj2).get(0)).g);
            case 10:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b = HttpConstants.CR;
                byte b2 = 14;
                return ad5.f(cs8.c((cs8) Collections.max(list, new p(b)), (cs8) Collections.max(list2, new p(b)))).a(list.size(), list2.size()).b((cs8) Collections.max(list, new p(b2)), (cs8) Collections.max(list2, new p(b2)), new p(b2)).e();
            case 11:
                return ((ur8) Collections.max((List) obj)).compareTo((ur8) Collections.max((List) obj2));
            case 12:
                return ((zr8) ((List) obj).get(0)).compareTo((zr8) ((List) obj2).get(0));
            case 13:
                return cs8.c((cs8) obj, (cs8) obj2);
            case 14:
                cs8 cs8Var = (cs8) obj;
                cs8 cs8Var2 = (cs8) obj2;
                boolean z = cs8Var.f;
                int i3 = cs8Var.k;
                hbo hboVarA = (z && cs8Var.i) ? ds8.k : ds8.k.a();
                cs8Var.g.getClass();
                cd5 cd5VarB = cd5.a.c(cs8Var.z, cs8Var2.z).b(Integer.valueOf(cs8Var.l), Integer.valueOf(cs8Var2.l), hboVarA);
                if (cs8Var.v && cs8Var.x) {
                    cd5VarB = cd5VarB.a(cs8Var.y, cs8Var2.y);
                }
                return cd5VarB.c(cs8Var.w, cs8Var2.w).b(Integer.valueOf(i3), Integer.valueOf(cs8Var2.k), hboVarA).e();
            case 15:
                yta ytaVar = (yta) obj;
                yta ytaVar2 = (yta) obj2;
                ytaVar2.getClass();
                ytaVar.getClass();
                Long l5 = ytaVar.c;
                if (l5 == null) {
                    return -1;
                }
                long jLongValue3 = l5.longValue();
                Long l6 = ytaVar2.c;
                if (l6 == null) {
                    return 1;
                }
                return Intrinsics.h(l6.longValue(), jLongValue3);
            case 16:
                return Intrinsics.g(((tzg) obj).b, ((tzg) obj2).b);
            case 17:
                return Integer.parseInt(((String) obj).split(ServerSentEventKt.COLON)[0]) - Integer.parseInt(((String) obj2).split(ServerSentEventKt.COLON)[0]);
            case 18:
                return ((mvf) obj).a.compareTo(((mvf) obj2).a);
            case 19:
                IntRange intRange = (IntRange) obj;
                IntRange intRange2 = (IntRange) obj2;
                return (intRange.c - intRange.b) - (intRange2.c - intRange2.b);
            case 20:
                return Intrinsics.g(((nzh) obj).getIndex(), ((nzh) obj2).getIndex());
            case 21:
                ubw ubwVar = (ubw) obj;
                ubw ubwVar2 = (ubw) obj2;
                long j = ubwVar.g;
                long j2 = ubwVar2.g;
                if (j - j2 == 0) {
                    return ubwVar.compareTo(ubwVar2);
                }
                return j < j2 ? -1 : 1;
            case 22:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            case 23:
                return ((er2) obj).a.compareTo(((er2) obj2).a);
            case 24:
                return ((tjw) obj).a - ((tjw) obj2).a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Float.compare(((tjw) obj).c, ((tjw) obj2).c);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vvw vvwVar = (vvw) obj;
                vvw vvwVar2 = (vvw) obj2;
                int iCompare = Integer.compare(vvwVar2.b, vvwVar.b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = vvwVar.c.compareTo(vvwVar2.c);
                return iCompareTo != 0 ? iCompareTo : vvwVar.d.compareTo(vvwVar2.d);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vvw vvwVar3 = (vvw) obj;
                vvw vvwVar4 = (vvw) obj2;
                int iCompare2 = Integer.compare(vvwVar4.a, vvwVar3.a);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo2 = vvwVar4.c.compareTo(vvwVar3.c);
                return iCompareTo2 != 0 ? iCompareTo2 : vvwVar4.d.compareTo(vvwVar3.d);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                runnable.getClass();
                runnable2.getClass();
                if (!(runnable instanceof t5r) || !(runnable2 instanceof t5r)) {
                    k530.l("Runnables must be PriorityRunnableFuture");
                    return 0;
                }
                Object obj3 = ((t5r) runnable).c;
                if (obj3 instanceof ebx) {
                    Object obj4 = ((t5r) runnable2).c;
                    if (obj4 instanceof ebx) {
                        return uwm.i.compare((ebx) obj3, (ebx) obj4);
                    }
                }
                String simpleName = ebx.class.getSimpleName();
                Class<?> cls = obj3.getClass();
                uos uosVar = tos.a;
                nxa.c("PriorityInfo must be of type ", simpleName, ", got ", uosVar.b(cls), " and ", uosVar.b(((t5r) runnable2).c.getClass()));
                return 0;
            default:
                vu2 vu2Var = (vu2) obj2;
                Class cls2 = ((vu2) obj).a.j;
                if (cls2 == MediaCodec.class) {
                    i = 2;
                } else {
                    i = (cls2 == h4r.class || cls2 == hcx.class) ? 0 : 1;
                }
                Class cls3 = vu2Var.a.j;
                if (cls3 == MediaCodec.class) {
                    i2 = 2;
                } else if (cls3 == h4r.class || cls3 == hcx.class) {
                    i2 = 0;
                }
                return i - i2;
        }
    }

    public /* synthetic */ p(byte b) {
        this.b = b;
    }
}
