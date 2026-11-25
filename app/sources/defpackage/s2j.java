package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.ExtractedText;
import android.widget.FrameLayout;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzaz;
import com.google.gson.JsonObject;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s2j {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    /* JADX WARN: Code duplicated, block: B:77:0x010f  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void A(final i99 i99Var, o7l o7lVar, int i, v7x v7xVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        int iOrdinal;
        int i9;
        boolean z;
        final v7x v7xVar2;
        final o7l o7lVar3;
        final int i10;
        f6s f6sVarE;
        o7l o7lVar4;
        final int i11;
        final v7x v7xVar3;
        final tfg tfgVar;
        final float fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats;
        final float fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
        boolean z2;
        boolean zE;
        Object objO0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2005460871);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(i99Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    i6 = i;
                    if (wceVar.f(i6)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 8;
                if (i8 != 0) {
                    i4 |= 3072;
                } else if ((i2 & 3072) == 0) {
                    if (v7xVar == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = v7xVar.ordinal();
                    }
                    if (wceVar.f(iOrdinal)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i4 |= i9;
                }
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        i11 = 4;
                    } else {
                        i11 = i6;
                    }
                    if (i8 != 0) {
                        v7xVar3 = v7x.Default;
                    } else {
                        v7xVar3 = v7xVar;
                    }
                    tfgVar = i99Var.a;
                    fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats();
                    fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m656getVerticalSpacingD9Ej5fM$shared_details_ui_stats();
                    o7l o7lVarJ0 = ut3.J0(phw.e(o7lVar4, 1.0f), 0.0f, 0.0f, 0.0f, v7xVar3.m652getBottomPaddingD9Ej5fM$shared_details_ui_stats(), 7);
                    boolean zH = wceVar.h(tfgVar);
                    if ((i4 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zE = zH | z2 | ((i4 & 896) == 256) | wceVar.e(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats) | wceVar.e(fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats);
                    objO0 = wceVar.o0();
                    if (zE || objO0 == qk5.a) {
                        objO0 = new Function2() { // from class: x7x
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i13;
                                List listJ;
                                Integer numValueOf;
                                Integer num;
                                fhx fhxVar = (fhx) obj;
                                b96 b96Var = (b96) obj2;
                                fhxVar.getClass();
                                tfg tfgVar2 = tfgVar;
                                List list = tfgVar2.b;
                                int size = list.size();
                                int i14 = 0;
                                if (size == 0) {
                                    return ook.w0(fhxVar, 0, 0, new o0x((byte) 17));
                                }
                                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                                Iterator it = list.iterator();
                                int i15 = 0;
                                while (true) {
                                    boolean zHasNext = it.hasNext();
                                    v7x v7xVar4 = v7xVar3;
                                    if (!zHasNext) {
                                        int i16 = i11;
                                        int iMin = Math.min(size, i16);
                                        int i17 = z7x.a[v7xVar4.ordinal()];
                                        if (i17 == 1) {
                                            i13 = ((znk) CollectionsKt.U(fhxVar.j("keyline_width", u8o.q))).S(e96.h(0, Integer.MAX_VALUE, 1, 1)).b;
                                        } else {
                                            if (i17 != 2) {
                                                k530.a();
                                                return null;
                                            }
                                            i13 = 0;
                                        }
                                        int iMax = (iMin - 1) * Math.max(fhxVar.N(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats), i13);
                                        long j = b96Var.a;
                                        int iH = (b96.h(j) - iMax) / iMin;
                                        if (size > i16) {
                                            int i18 = (size + 1) / 2;
                                            listJ = iz4.j(Integer.valueOf(i18), Integer.valueOf(size - i18));
                                        } else {
                                            if (!arrayList.isEmpty()) {
                                                Iterator it2 = arrayList.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (((Number) it2.next()).intValue() > iH) {
                                                            int i19 = (size + 1) / 2;
                                                            listJ = iz4.j(Integer.valueOf(i19), Integer.valueOf(size - i19));
                                                        }
                                                    }
                                                }
                                            }
                                            listJ = a.c(Integer.valueOf(size));
                                        }
                                        final int i20 = listJ.size() == 1 ? i13 : 0;
                                        List list2 = listJ;
                                        final ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                        Iterator it3 = list2.iterator();
                                        while (it3.hasNext()) {
                                            int iIntValue = ((Number) it3.next()).intValue();
                                            arrayList2.add(Integer.valueOf((b96.h(j) - ((iIntValue - 1) * i20)) / iIntValue));
                                        }
                                        final ArrayList arrayList3 = new ArrayList();
                                        cls clsVar = new cls();
                                        Iterator it4 = list2.iterator();
                                        int i21 = 0;
                                        while (it4.hasNext()) {
                                            Object next = it4.next();
                                            int i22 = i21 + 1;
                                            if (i21 < 0) {
                                                iz4.p();
                                                throw null;
                                            }
                                            IntRange intRangeL = ixr.l(i14, ((Number) next).intValue());
                                            ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                                            Iterator it5 = intRangeL.iterator();
                                            while (((oug) it5).d) {
                                                ((hug) it5).nextInt();
                                                Iterator it6 = it4;
                                                List list3 = list;
                                                Iterator it7 = it5;
                                                List listJ2 = fhxVar.j(fbu.f(clsVar.b, "final_item_"), new gh5(true, -800265597, new zmu((byte) 16, clsVar, (x89) list.get(clsVar.b), v7xVar4)));
                                                clsVar.b++;
                                                List list4 = listJ2;
                                                ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                                Iterator it8 = list4.iterator();
                                                while (it8.hasNext()) {
                                                    znk znkVar = (znk) it8.next();
                                                    int iIntValue2 = ((Number) arrayList2.get(i21)).intValue();
                                                    if (iIntValue2 < 0) {
                                                        img.a("width must be >= 0");
                                                    }
                                                    Iterator it9 = it8;
                                                    int i23 = i21;
                                                    v7x v7xVar5 = v7xVar4;
                                                    arrayList5.add(znkVar.S(e96.h(iIntValue2, iIntValue2, 0, Integer.MAX_VALUE)));
                                                    it8 = it9;
                                                    v7xVar4 = v7xVar5;
                                                    i21 = i23;
                                                }
                                                arrayList4.add(arrayList5);
                                                it4 = it6;
                                                list = list3;
                                                it5 = it7;
                                            }
                                            arrayList3.add(jz4.r(arrayList4));
                                            i21 = i22;
                                            it4 = it4;
                                            i14 = 0;
                                        }
                                        v7x v7xVar6 = v7xVar4;
                                        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
                                        Iterator it10 = arrayList3.iterator();
                                        while (it10.hasNext()) {
                                            Iterator it11 = ((List) it10.next()).iterator();
                                            if (it11.hasNext()) {
                                                numValueOf = Integer.valueOf(((jdq) it11.next()).c);
                                                while (it11.hasNext()) {
                                                    Integer numValueOf2 = Integer.valueOf(((jdq) it11.next()).c);
                                                    if (numValueOf.compareTo(numValueOf2) < 0) {
                                                        numValueOf = numValueOf2;
                                                    }
                                                }
                                            } else {
                                                numValueOf = null;
                                            }
                                            arrayList6.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                                        }
                                        int iD0 = CollectionsKt.D0(arrayList6);
                                        float f = fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
                                        int size2 = ((arrayList3.size() - 1) * fhxVar.N(f)) + iD0;
                                        final int iN = fhxVar.N(v7xVar6.m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats());
                                        int size3 = arrayList3.size();
                                        final ArrayList arrayList7 = new ArrayList(size3);
                                        int i24 = 0;
                                        while (i24 < size3) {
                                            IntRange intRangeL2 = ixr.l(1, ((Number) listJ.get(i24)).intValue());
                                            ArrayList arrayList8 = new ArrayList(jz4.q(10, intRangeL2));
                                            Iterator it12 = intRangeL2.iterator();
                                            while (((oug) it12).d) {
                                                float f2 = f;
                                                znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(d6e.l("divider_", i24, ((hug) it12).nextInt(), "_"), u8o.r));
                                                int iIntValue3 = ((Number) arrayList6.get(i24)).intValue();
                                                if (iIntValue3 < 0) {
                                                    img.a("height must be >= 0");
                                                }
                                                List list5 = listJ;
                                                ArrayList arrayList9 = arrayList6;
                                                int i25 = size3;
                                                arrayList8.add(znkVar2.S(e96.h(0, Integer.MAX_VALUE, iIntValue3, iIntValue3)));
                                                size3 = i25;
                                                listJ = list5;
                                                arrayList6 = arrayList9;
                                                f = f2;
                                            }
                                            arrayList7.add(arrayList8);
                                            i24++;
                                            listJ = listJ;
                                        }
                                        final float f3 = f;
                                        final ArrayList arrayList10 = arrayList6;
                                        return ook.w0(fhxVar, b96.h(j), size2, new Function1() { // from class: w7x
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                idq idqVar = (idq) obj3;
                                                idqVar.getClass();
                                                int i26 = 0;
                                                int iN2 = 0;
                                                for (Object obj4 : arrayList3) {
                                                    int i27 = i26 + 1;
                                                    if (i26 < 0) {
                                                        iz4.p();
                                                        throw null;
                                                    }
                                                    int iIntValue4 = ((Number) arrayList2.get(i26)).intValue();
                                                    int i28 = 0;
                                                    int i29 = 0;
                                                    for (Object obj5 : (List) obj4) {
                                                        int i30 = i28 + 1;
                                                        if (i28 < 0) {
                                                            iz4.p();
                                                            throw null;
                                                        }
                                                        idqVar.r((jdq) obj5, i29, iN2, 0.0f);
                                                        jdq jdqVar = (jdq) CollectionsKt.W(i28, (List) arrayList7.get(i26));
                                                        int i31 = i20;
                                                        if (jdqVar != null) {
                                                            idqVar.r(jdqVar, i31 > 0 ? i29 + iIntValue4 : ((i29 + iIntValue4) - iN) - jdqVar.b, iN2, 0.0f);
                                                        }
                                                        i29 += i31 + iIntValue4;
                                                        i28 = i30;
                                                    }
                                                    iN2 += idqVar.N(f3) + ((Number) arrayList10.get(i26)).intValue();
                                                    i26 = i27;
                                                }
                                                return Unit.a;
                                            }
                                        });
                                    }
                                    Object next2 = it.next();
                                    int i26 = i15 + 1;
                                    if (i15 < 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    List listJ3 = fhxVar.j(fbu.f(i15, "measure_"), new gh5(true, -264119808, new nko((x89) next2, i15, v7xVar4)));
                                    ArrayList arrayList11 = new ArrayList(jz4.q(10, listJ3));
                                    Iterator it13 = listJ3.iterator();
                                    while (it13.hasNext()) {
                                        arrayList11.add(((znk) it13.next()).S(e96.b(0, 0, 0, 0, 15)));
                                    }
                                    Iterator it14 = arrayList11.iterator();
                                    if (it14.hasNext()) {
                                        Integer numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                        while (true) {
                                            num = numValueOf3;
                                            do {
                                                if (!it14.hasNext()) {
                                                    break;
                                                }
                                                numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                            } while (num.compareTo(numValueOf3) >= 0);
                                        }
                                    } else {
                                        num = null;
                                    }
                                    arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
                                    i15 = i26;
                                }
                            }
                        };
                        wceVar.R0(objO0);
                    }
                    jq6.k(o7lVarJ0, (Function2) objO0, wceVar, 0, 0);
                    o7lVar3 = o7lVar4;
                    i10 = i11;
                    v7xVar2 = v7xVar3;
                } else {
                    wceVar.w0();
                    v7xVar2 = v7xVar;
                    o7lVar3 = o7lVar2;
                    i10 = i6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: y7x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            s2j.A(i99Var, o7lVar3, i10, v7xVar2, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 384;
            i6 = i;
            i8 = i3 & 8;
            if (i8 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (v7xVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = v7xVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    i11 = 4;
                } else {
                    i11 = i6;
                }
                if (i8 != 0) {
                    v7xVar3 = v7x.Default;
                } else {
                    v7xVar3 = v7xVar;
                }
                tfgVar = i99Var.a;
                fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats();
                fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m656getVerticalSpacingD9Ej5fM$shared_details_ui_stats();
                o7l o7lVarJ1 = ut3.J0(phw.e(o7lVar4, 1.0f), 0.0f, 0.0f, 0.0f, v7xVar3.m652getBottomPaddingD9Ej5fM$shared_details_ui_stats(), 7);
                boolean zH2 = wceVar.h(tfgVar);
                if ((i4 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zE = zH2 | z2 | ((i4 & 896) == 256) | wceVar.e(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats) | wceVar.e(fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats);
                objO0 = wceVar.o0();
                if (zE) {
                    objO0 = new Function2() { // from class: x7x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13;
                            List listJ;
                            Integer numValueOf;
                            Integer num;
                            fhx fhxVar = (fhx) obj;
                            b96 b96Var = (b96) obj2;
                            fhxVar.getClass();
                            tfg tfgVar2 = tfgVar;
                            List list = tfgVar2.b;
                            int size = list.size();
                            int i14 = 0;
                            if (size == 0) {
                                return ook.w0(fhxVar, 0, 0, new o0x((byte) 17));
                            }
                            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                            Iterator it = list.iterator();
                            int i15 = 0;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                v7x v7xVar4 = v7xVar3;
                                if (!zHasNext) {
                                    int i16 = i11;
                                    int iMin = Math.min(size, i16);
                                    int i17 = z7x.a[v7xVar4.ordinal()];
                                    if (i17 == 1) {
                                        i13 = ((znk) CollectionsKt.U(fhxVar.j("keyline_width", u8o.q))).S(e96.h(0, Integer.MAX_VALUE, 1, 1)).b;
                                    } else {
                                        if (i17 != 2) {
                                            k530.a();
                                            return null;
                                        }
                                        i13 = 0;
                                    }
                                    int iMax = (iMin - 1) * Math.max(fhxVar.N(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats), i13);
                                    long j = b96Var.a;
                                    int iH = (b96.h(j) - iMax) / iMin;
                                    if (size > i16) {
                                        int i19 = (size + 1) / 2;
                                        listJ = iz4.j(Integer.valueOf(i19), Integer.valueOf(size - i19));
                                    } else {
                                        if (!arrayList.isEmpty()) {
                                            Iterator it2 = arrayList.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (((Number) it2.next()).intValue() > iH) {
                                                        int i110 = (size + 1) / 2;
                                                        listJ = iz4.j(Integer.valueOf(i110), Integer.valueOf(size - i110));
                                                    }
                                                }
                                            }
                                        }
                                        listJ = a.c(Integer.valueOf(size));
                                    }
                                    final int i20 = listJ.size() == 1 ? i13 : 0;
                                    List list2 = listJ;
                                    final ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        int iIntValue = ((Number) it3.next()).intValue();
                                        arrayList2.add(Integer.valueOf((b96.h(j) - ((iIntValue - 1) * i20)) / iIntValue));
                                    }
                                    final ArrayList arrayList3 = new ArrayList();
                                    cls clsVar = new cls();
                                    Iterator it4 = list2.iterator();
                                    int i21 = 0;
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        int i22 = i21 + 1;
                                        if (i21 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        IntRange intRangeL = ixr.l(i14, ((Number) next).intValue());
                                        ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                                        Iterator it5 = intRangeL.iterator();
                                        while (((oug) it5).d) {
                                            ((hug) it5).nextInt();
                                            Iterator it6 = it4;
                                            List list3 = list;
                                            Iterator it7 = it5;
                                            List listJ2 = fhxVar.j(fbu.f(clsVar.b, "final_item_"), new gh5(true, -800265597, new zmu((byte) 16, clsVar, (x89) list.get(clsVar.b), v7xVar4)));
                                            clsVar.b++;
                                            List list4 = listJ2;
                                            ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                            Iterator it8 = list4.iterator();
                                            while (it8.hasNext()) {
                                                znk znkVar = (znk) it8.next();
                                                int iIntValue2 = ((Number) arrayList2.get(i21)).intValue();
                                                if (iIntValue2 < 0) {
                                                    img.a("width must be >= 0");
                                                }
                                                Iterator it9 = it8;
                                                int i23 = i21;
                                                v7x v7xVar5 = v7xVar4;
                                                arrayList5.add(znkVar.S(e96.h(iIntValue2, iIntValue2, 0, Integer.MAX_VALUE)));
                                                it8 = it9;
                                                v7xVar4 = v7xVar5;
                                                i21 = i23;
                                            }
                                            arrayList4.add(arrayList5);
                                            it4 = it6;
                                            list = list3;
                                            it5 = it7;
                                        }
                                        arrayList3.add(jz4.r(arrayList4));
                                        i21 = i22;
                                        it4 = it4;
                                        i14 = 0;
                                    }
                                    v7x v7xVar6 = v7xVar4;
                                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
                                    Iterator it10 = arrayList3.iterator();
                                    while (it10.hasNext()) {
                                        Iterator it11 = ((List) it10.next()).iterator();
                                        if (it11.hasNext()) {
                                            numValueOf = Integer.valueOf(((jdq) it11.next()).c);
                                            while (it11.hasNext()) {
                                                Integer numValueOf2 = Integer.valueOf(((jdq) it11.next()).c);
                                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                                    numValueOf = numValueOf2;
                                                }
                                            }
                                        } else {
                                            numValueOf = null;
                                        }
                                        arrayList6.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                                    }
                                    int iD0 = CollectionsKt.D0(arrayList6);
                                    float f = fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
                                    int size2 = ((arrayList3.size() - 1) * fhxVar.N(f)) + iD0;
                                    final int iN = fhxVar.N(v7xVar6.m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats());
                                    int size3 = arrayList3.size();
                                    final ArrayList arrayList7 = new ArrayList(size3);
                                    int i24 = 0;
                                    while (i24 < size3) {
                                        IntRange intRangeL2 = ixr.l(1, ((Number) listJ.get(i24)).intValue());
                                        ArrayList arrayList8 = new ArrayList(jz4.q(10, intRangeL2));
                                        Iterator it12 = intRangeL2.iterator();
                                        while (((oug) it12).d) {
                                            float f2 = f;
                                            znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(d6e.l("divider_", i24, ((hug) it12).nextInt(), "_"), u8o.r));
                                            int iIntValue3 = ((Number) arrayList6.get(i24)).intValue();
                                            if (iIntValue3 < 0) {
                                                img.a("height must be >= 0");
                                            }
                                            List list5 = listJ;
                                            ArrayList arrayList9 = arrayList6;
                                            int i25 = size3;
                                            arrayList8.add(znkVar2.S(e96.h(0, Integer.MAX_VALUE, iIntValue3, iIntValue3)));
                                            size3 = i25;
                                            listJ = list5;
                                            arrayList6 = arrayList9;
                                            f = f2;
                                        }
                                        arrayList7.add(arrayList8);
                                        i24++;
                                        listJ = listJ;
                                    }
                                    final float f3 = f;
                                    final ArrayList arrayList10 = arrayList6;
                                    return ook.w0(fhxVar, b96.h(j), size2, new Function1() { // from class: w7x
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            idq idqVar = (idq) obj3;
                                            idqVar.getClass();
                                            int i26 = 0;
                                            int iN2 = 0;
                                            for (Object obj4 : arrayList3) {
                                                int i27 = i26 + 1;
                                                if (i26 < 0) {
                                                    iz4.p();
                                                    throw null;
                                                }
                                                int iIntValue4 = ((Number) arrayList2.get(i26)).intValue();
                                                int i28 = 0;
                                                int i29 = 0;
                                                for (Object obj5 : (List) obj4) {
                                                    int i30 = i28 + 1;
                                                    if (i28 < 0) {
                                                        iz4.p();
                                                        throw null;
                                                    }
                                                    idqVar.r((jdq) obj5, i29, iN2, 0.0f);
                                                    jdq jdqVar = (jdq) CollectionsKt.W(i28, (List) arrayList7.get(i26));
                                                    int i31 = i20;
                                                    if (jdqVar != null) {
                                                        idqVar.r(jdqVar, i31 > 0 ? i29 + iIntValue4 : ((i29 + iIntValue4) - iN) - jdqVar.b, iN2, 0.0f);
                                                    }
                                                    i29 += i31 + iIntValue4;
                                                    i28 = i30;
                                                }
                                                iN2 += idqVar.N(f3) + ((Number) arrayList10.get(i26)).intValue();
                                                i26 = i27;
                                            }
                                            return Unit.a;
                                        }
                                    });
                                }
                                Object next2 = it.next();
                                int i26 = i15 + 1;
                                if (i15 < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                List listJ3 = fhxVar.j(fbu.f(i15, "measure_"), new gh5(true, -264119808, new nko((x89) next2, i15, v7xVar4)));
                                ArrayList arrayList11 = new ArrayList(jz4.q(10, listJ3));
                                Iterator it13 = listJ3.iterator();
                                while (it13.hasNext()) {
                                    arrayList11.add(((znk) it13.next()).S(e96.b(0, 0, 0, 0, 15)));
                                }
                                Iterator it14 = arrayList11.iterator();
                                if (it14.hasNext()) {
                                    Integer numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                    while (true) {
                                        num = numValueOf3;
                                        do {
                                            if (!it14.hasNext()) {
                                                break;
                                            }
                                            numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                        } while (num.compareTo(numValueOf3) >= 0);
                                    }
                                } else {
                                    num = null;
                                }
                                arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
                                i15 = i26;
                            }
                        }
                    };
                    wceVar.R0(objO0);
                } else {
                    objO0 = new Function2() { // from class: x7x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13;
                            List listJ;
                            Integer numValueOf;
                            Integer num;
                            fhx fhxVar = (fhx) obj;
                            b96 b96Var = (b96) obj2;
                            fhxVar.getClass();
                            tfg tfgVar2 = tfgVar;
                            List list = tfgVar2.b;
                            int size = list.size();
                            int i14 = 0;
                            if (size == 0) {
                                return ook.w0(fhxVar, 0, 0, new o0x((byte) 17));
                            }
                            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                            Iterator it = list.iterator();
                            int i15 = 0;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                v7x v7xVar4 = v7xVar3;
                                if (!zHasNext) {
                                    int i16 = i11;
                                    int iMin = Math.min(size, i16);
                                    int i17 = z7x.a[v7xVar4.ordinal()];
                                    if (i17 == 1) {
                                        i13 = ((znk) CollectionsKt.U(fhxVar.j("keyline_width", u8o.q))).S(e96.h(0, Integer.MAX_VALUE, 1, 1)).b;
                                    } else {
                                        if (i17 != 2) {
                                            k530.a();
                                            return null;
                                        }
                                        i13 = 0;
                                    }
                                    int iMax = (iMin - 1) * Math.max(fhxVar.N(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats), i13);
                                    long j = b96Var.a;
                                    int iH = (b96.h(j) - iMax) / iMin;
                                    if (size > i16) {
                                        int i110 = (size + 1) / 2;
                                        listJ = iz4.j(Integer.valueOf(i110), Integer.valueOf(size - i110));
                                    } else {
                                        if (!arrayList.isEmpty()) {
                                            Iterator it2 = arrayList.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (((Number) it2.next()).intValue() > iH) {
                                                        int i111 = (size + 1) / 2;
                                                        listJ = iz4.j(Integer.valueOf(i111), Integer.valueOf(size - i111));
                                                    }
                                                }
                                            }
                                        }
                                        listJ = a.c(Integer.valueOf(size));
                                    }
                                    final int i20 = listJ.size() == 1 ? i13 : 0;
                                    List list2 = listJ;
                                    final ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        int iIntValue = ((Number) it3.next()).intValue();
                                        arrayList2.add(Integer.valueOf((b96.h(j) - ((iIntValue - 1) * i20)) / iIntValue));
                                    }
                                    final ArrayList arrayList3 = new ArrayList();
                                    cls clsVar = new cls();
                                    Iterator it4 = list2.iterator();
                                    int i21 = 0;
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        int i22 = i21 + 1;
                                        if (i21 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        IntRange intRangeL = ixr.l(i14, ((Number) next).intValue());
                                        ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                                        Iterator it5 = intRangeL.iterator();
                                        while (((oug) it5).d) {
                                            ((hug) it5).nextInt();
                                            Iterator it6 = it4;
                                            List list3 = list;
                                            Iterator it7 = it5;
                                            List listJ2 = fhxVar.j(fbu.f(clsVar.b, "final_item_"), new gh5(true, -800265597, new zmu((byte) 16, clsVar, (x89) list.get(clsVar.b), v7xVar4)));
                                            clsVar.b++;
                                            List list4 = listJ2;
                                            ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                            Iterator it8 = list4.iterator();
                                            while (it8.hasNext()) {
                                                znk znkVar = (znk) it8.next();
                                                int iIntValue2 = ((Number) arrayList2.get(i21)).intValue();
                                                if (iIntValue2 < 0) {
                                                    img.a("width must be >= 0");
                                                }
                                                Iterator it9 = it8;
                                                int i23 = i21;
                                                v7x v7xVar5 = v7xVar4;
                                                arrayList5.add(znkVar.S(e96.h(iIntValue2, iIntValue2, 0, Integer.MAX_VALUE)));
                                                it8 = it9;
                                                v7xVar4 = v7xVar5;
                                                i21 = i23;
                                            }
                                            arrayList4.add(arrayList5);
                                            it4 = it6;
                                            list = list3;
                                            it5 = it7;
                                        }
                                        arrayList3.add(jz4.r(arrayList4));
                                        i21 = i22;
                                        it4 = it4;
                                        i14 = 0;
                                    }
                                    v7x v7xVar6 = v7xVar4;
                                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
                                    Iterator it10 = arrayList3.iterator();
                                    while (it10.hasNext()) {
                                        Iterator it11 = ((List) it10.next()).iterator();
                                        if (it11.hasNext()) {
                                            numValueOf = Integer.valueOf(((jdq) it11.next()).c);
                                            while (it11.hasNext()) {
                                                Integer numValueOf2 = Integer.valueOf(((jdq) it11.next()).c);
                                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                                    numValueOf = numValueOf2;
                                                }
                                            }
                                        } else {
                                            numValueOf = null;
                                        }
                                        arrayList6.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                                    }
                                    int iD0 = CollectionsKt.D0(arrayList6);
                                    float f = fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
                                    int size2 = ((arrayList3.size() - 1) * fhxVar.N(f)) + iD0;
                                    final int iN = fhxVar.N(v7xVar6.m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats());
                                    int size3 = arrayList3.size();
                                    final ArrayList arrayList7 = new ArrayList(size3);
                                    int i24 = 0;
                                    while (i24 < size3) {
                                        IntRange intRangeL2 = ixr.l(1, ((Number) listJ.get(i24)).intValue());
                                        ArrayList arrayList8 = new ArrayList(jz4.q(10, intRangeL2));
                                        Iterator it12 = intRangeL2.iterator();
                                        while (((oug) it12).d) {
                                            float f2 = f;
                                            znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(d6e.l("divider_", i24, ((hug) it12).nextInt(), "_"), u8o.r));
                                            int iIntValue3 = ((Number) arrayList6.get(i24)).intValue();
                                            if (iIntValue3 < 0) {
                                                img.a("height must be >= 0");
                                            }
                                            List list5 = listJ;
                                            ArrayList arrayList9 = arrayList6;
                                            int i25 = size3;
                                            arrayList8.add(znkVar2.S(e96.h(0, Integer.MAX_VALUE, iIntValue3, iIntValue3)));
                                            size3 = i25;
                                            listJ = list5;
                                            arrayList6 = arrayList9;
                                            f = f2;
                                        }
                                        arrayList7.add(arrayList8);
                                        i24++;
                                        listJ = listJ;
                                    }
                                    final float f3 = f;
                                    final ArrayList arrayList10 = arrayList6;
                                    return ook.w0(fhxVar, b96.h(j), size2, new Function1() { // from class: w7x
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            idq idqVar = (idq) obj3;
                                            idqVar.getClass();
                                            int i26 = 0;
                                            int iN2 = 0;
                                            for (Object obj4 : arrayList3) {
                                                int i27 = i26 + 1;
                                                if (i26 < 0) {
                                                    iz4.p();
                                                    throw null;
                                                }
                                                int iIntValue4 = ((Number) arrayList2.get(i26)).intValue();
                                                int i28 = 0;
                                                int i29 = 0;
                                                for (Object obj5 : (List) obj4) {
                                                    int i30 = i28 + 1;
                                                    if (i28 < 0) {
                                                        iz4.p();
                                                        throw null;
                                                    }
                                                    idqVar.r((jdq) obj5, i29, iN2, 0.0f);
                                                    jdq jdqVar = (jdq) CollectionsKt.W(i28, (List) arrayList7.get(i26));
                                                    int i31 = i20;
                                                    if (jdqVar != null) {
                                                        idqVar.r(jdqVar, i31 > 0 ? i29 + iIntValue4 : ((i29 + iIntValue4) - iN) - jdqVar.b, iN2, 0.0f);
                                                    }
                                                    i29 += i31 + iIntValue4;
                                                    i28 = i30;
                                                }
                                                iN2 += idqVar.N(f3) + ((Number) arrayList10.get(i26)).intValue();
                                                i26 = i27;
                                            }
                                            return Unit.a;
                                        }
                                    });
                                }
                                Object next2 = it.next();
                                int i26 = i15 + 1;
                                if (i15 < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                List listJ3 = fhxVar.j(fbu.f(i15, "measure_"), new gh5(true, -264119808, new nko((x89) next2, i15, v7xVar4)));
                                ArrayList arrayList11 = new ArrayList(jz4.q(10, listJ3));
                                Iterator it13 = listJ3.iterator();
                                while (it13.hasNext()) {
                                    arrayList11.add(((znk) it13.next()).S(e96.b(0, 0, 0, 0, 15)));
                                }
                                Iterator it14 = arrayList11.iterator();
                                if (it14.hasNext()) {
                                    Integer numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                    while (true) {
                                        num = numValueOf3;
                                        do {
                                            if (!it14.hasNext()) {
                                                break;
                                            }
                                            numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                        } while (num.compareTo(numValueOf3) >= 0);
                                    }
                                } else {
                                    num = null;
                                }
                                arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
                                i15 = i26;
                            }
                        }
                    };
                    wceVar.R0(objO0);
                }
                jq6.k(o7lVarJ1, (Function2) objO0, wceVar, 0, 0);
                o7lVar3 = o7lVar4;
                i10 = i11;
                v7xVar2 = v7xVar3;
            } else {
                wceVar.w0();
                v7xVar2 = v7xVar;
                o7lVar3 = o7lVar2;
                i10 = i6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: y7x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        s2j.A(i99Var, o7lVar3, i10, v7xVar2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                i6 = i;
                if (wceVar.f(i6)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i4 |= i7;
            }
            i8 = i3 & 8;
            if (i8 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (v7xVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = v7xVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    i11 = 4;
                } else {
                    i11 = i6;
                }
                if (i8 != 0) {
                    v7xVar3 = v7x.Default;
                } else {
                    v7xVar3 = v7xVar;
                }
                tfgVar = i99Var.a;
                fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats();
                fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m656getVerticalSpacingD9Ej5fM$shared_details_ui_stats();
                o7l o7lVarJ2 = ut3.J0(phw.e(o7lVar4, 1.0f), 0.0f, 0.0f, 0.0f, v7xVar3.m652getBottomPaddingD9Ej5fM$shared_details_ui_stats(), 7);
                boolean zH3 = wceVar.h(tfgVar);
                if ((i4 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zE = zH3 | z2 | ((i4 & 896) == 256) | wceVar.e(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats) | wceVar.e(fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats);
                objO0 = wceVar.o0();
                if (zE) {
                    objO0 = new Function2() { // from class: x7x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13;
                            List listJ;
                            Integer numValueOf;
                            Integer num;
                            fhx fhxVar = (fhx) obj;
                            b96 b96Var = (b96) obj2;
                            fhxVar.getClass();
                            tfg tfgVar2 = tfgVar;
                            List list = tfgVar2.b;
                            int size = list.size();
                            int i14 = 0;
                            if (size == 0) {
                                return ook.w0(fhxVar, 0, 0, new o0x((byte) 17));
                            }
                            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                            Iterator it = list.iterator();
                            int i15 = 0;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                v7x v7xVar4 = v7xVar3;
                                if (!zHasNext) {
                                    int i16 = i11;
                                    int iMin = Math.min(size, i16);
                                    int i17 = z7x.a[v7xVar4.ordinal()];
                                    if (i17 == 1) {
                                        i13 = ((znk) CollectionsKt.U(fhxVar.j("keyline_width", u8o.q))).S(e96.h(0, Integer.MAX_VALUE, 1, 1)).b;
                                    } else {
                                        if (i17 != 2) {
                                            k530.a();
                                            return null;
                                        }
                                        i13 = 0;
                                    }
                                    int iMax = (iMin - 1) * Math.max(fhxVar.N(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats), i13);
                                    long j = b96Var.a;
                                    int iH = (b96.h(j) - iMax) / iMin;
                                    if (size > i16) {
                                        int i111 = (size + 1) / 2;
                                        listJ = iz4.j(Integer.valueOf(i111), Integer.valueOf(size - i111));
                                    } else {
                                        if (!arrayList.isEmpty()) {
                                            Iterator it2 = arrayList.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (((Number) it2.next()).intValue() > iH) {
                                                        int i112 = (size + 1) / 2;
                                                        listJ = iz4.j(Integer.valueOf(i112), Integer.valueOf(size - i112));
                                                    }
                                                }
                                            }
                                        }
                                        listJ = a.c(Integer.valueOf(size));
                                    }
                                    final int i20 = listJ.size() == 1 ? i13 : 0;
                                    List list2 = listJ;
                                    final ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        int iIntValue = ((Number) it3.next()).intValue();
                                        arrayList2.add(Integer.valueOf((b96.h(j) - ((iIntValue - 1) * i20)) / iIntValue));
                                    }
                                    final ArrayList arrayList3 = new ArrayList();
                                    cls clsVar = new cls();
                                    Iterator it4 = list2.iterator();
                                    int i21 = 0;
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        int i22 = i21 + 1;
                                        if (i21 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        IntRange intRangeL = ixr.l(i14, ((Number) next).intValue());
                                        ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                                        Iterator it5 = intRangeL.iterator();
                                        while (((oug) it5).d) {
                                            ((hug) it5).nextInt();
                                            Iterator it6 = it4;
                                            List list3 = list;
                                            Iterator it7 = it5;
                                            List listJ2 = fhxVar.j(fbu.f(clsVar.b, "final_item_"), new gh5(true, -800265597, new zmu((byte) 16, clsVar, (x89) list.get(clsVar.b), v7xVar4)));
                                            clsVar.b++;
                                            List list4 = listJ2;
                                            ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                            Iterator it8 = list4.iterator();
                                            while (it8.hasNext()) {
                                                znk znkVar = (znk) it8.next();
                                                int iIntValue2 = ((Number) arrayList2.get(i21)).intValue();
                                                if (iIntValue2 < 0) {
                                                    img.a("width must be >= 0");
                                                }
                                                Iterator it9 = it8;
                                                int i23 = i21;
                                                v7x v7xVar5 = v7xVar4;
                                                arrayList5.add(znkVar.S(e96.h(iIntValue2, iIntValue2, 0, Integer.MAX_VALUE)));
                                                it8 = it9;
                                                v7xVar4 = v7xVar5;
                                                i21 = i23;
                                            }
                                            arrayList4.add(arrayList5);
                                            it4 = it6;
                                            list = list3;
                                            it5 = it7;
                                        }
                                        arrayList3.add(jz4.r(arrayList4));
                                        i21 = i22;
                                        it4 = it4;
                                        i14 = 0;
                                    }
                                    v7x v7xVar6 = v7xVar4;
                                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
                                    Iterator it10 = arrayList3.iterator();
                                    while (it10.hasNext()) {
                                        Iterator it11 = ((List) it10.next()).iterator();
                                        if (it11.hasNext()) {
                                            numValueOf = Integer.valueOf(((jdq) it11.next()).c);
                                            while (it11.hasNext()) {
                                                Integer numValueOf2 = Integer.valueOf(((jdq) it11.next()).c);
                                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                                    numValueOf = numValueOf2;
                                                }
                                            }
                                        } else {
                                            numValueOf = null;
                                        }
                                        arrayList6.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                                    }
                                    int iD0 = CollectionsKt.D0(arrayList6);
                                    float f = fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
                                    int size2 = ((arrayList3.size() - 1) * fhxVar.N(f)) + iD0;
                                    final int iN = fhxVar.N(v7xVar6.m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats());
                                    int size3 = arrayList3.size();
                                    final ArrayList arrayList7 = new ArrayList(size3);
                                    int i24 = 0;
                                    while (i24 < size3) {
                                        IntRange intRangeL2 = ixr.l(1, ((Number) listJ.get(i24)).intValue());
                                        ArrayList arrayList8 = new ArrayList(jz4.q(10, intRangeL2));
                                        Iterator it12 = intRangeL2.iterator();
                                        while (((oug) it12).d) {
                                            float f2 = f;
                                            znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(d6e.l("divider_", i24, ((hug) it12).nextInt(), "_"), u8o.r));
                                            int iIntValue3 = ((Number) arrayList6.get(i24)).intValue();
                                            if (iIntValue3 < 0) {
                                                img.a("height must be >= 0");
                                            }
                                            List list5 = listJ;
                                            ArrayList arrayList9 = arrayList6;
                                            int i25 = size3;
                                            arrayList8.add(znkVar2.S(e96.h(0, Integer.MAX_VALUE, iIntValue3, iIntValue3)));
                                            size3 = i25;
                                            listJ = list5;
                                            arrayList6 = arrayList9;
                                            f = f2;
                                        }
                                        arrayList7.add(arrayList8);
                                        i24++;
                                        listJ = listJ;
                                    }
                                    final float f3 = f;
                                    final ArrayList arrayList10 = arrayList6;
                                    return ook.w0(fhxVar, b96.h(j), size2, new Function1() { // from class: w7x
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            idq idqVar = (idq) obj3;
                                            idqVar.getClass();
                                            int i26 = 0;
                                            int iN2 = 0;
                                            for (Object obj4 : arrayList3) {
                                                int i27 = i26 + 1;
                                                if (i26 < 0) {
                                                    iz4.p();
                                                    throw null;
                                                }
                                                int iIntValue4 = ((Number) arrayList2.get(i26)).intValue();
                                                int i28 = 0;
                                                int i29 = 0;
                                                for (Object obj5 : (List) obj4) {
                                                    int i30 = i28 + 1;
                                                    if (i28 < 0) {
                                                        iz4.p();
                                                        throw null;
                                                    }
                                                    idqVar.r((jdq) obj5, i29, iN2, 0.0f);
                                                    jdq jdqVar = (jdq) CollectionsKt.W(i28, (List) arrayList7.get(i26));
                                                    int i31 = i20;
                                                    if (jdqVar != null) {
                                                        idqVar.r(jdqVar, i31 > 0 ? i29 + iIntValue4 : ((i29 + iIntValue4) - iN) - jdqVar.b, iN2, 0.0f);
                                                    }
                                                    i29 += i31 + iIntValue4;
                                                    i28 = i30;
                                                }
                                                iN2 += idqVar.N(f3) + ((Number) arrayList10.get(i26)).intValue();
                                                i26 = i27;
                                            }
                                            return Unit.a;
                                        }
                                    });
                                }
                                Object next2 = it.next();
                                int i26 = i15 + 1;
                                if (i15 < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                List listJ3 = fhxVar.j(fbu.f(i15, "measure_"), new gh5(true, -264119808, new nko((x89) next2, i15, v7xVar4)));
                                ArrayList arrayList11 = new ArrayList(jz4.q(10, listJ3));
                                Iterator it13 = listJ3.iterator();
                                while (it13.hasNext()) {
                                    arrayList11.add(((znk) it13.next()).S(e96.b(0, 0, 0, 0, 15)));
                                }
                                Iterator it14 = arrayList11.iterator();
                                if (it14.hasNext()) {
                                    Integer numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                    while (true) {
                                        num = numValueOf3;
                                        do {
                                            if (!it14.hasNext()) {
                                                break;
                                            }
                                            numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                        } while (num.compareTo(numValueOf3) >= 0);
                                    }
                                } else {
                                    num = null;
                                }
                                arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
                                i15 = i26;
                            }
                        }
                    };
                    wceVar.R0(objO0);
                } else {
                    objO0 = new Function2() { // from class: x7x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13;
                            List listJ;
                            Integer numValueOf;
                            Integer num;
                            fhx fhxVar = (fhx) obj;
                            b96 b96Var = (b96) obj2;
                            fhxVar.getClass();
                            tfg tfgVar2 = tfgVar;
                            List list = tfgVar2.b;
                            int size = list.size();
                            int i14 = 0;
                            if (size == 0) {
                                return ook.w0(fhxVar, 0, 0, new o0x((byte) 17));
                            }
                            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                            Iterator it = list.iterator();
                            int i15 = 0;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                v7x v7xVar4 = v7xVar3;
                                if (!zHasNext) {
                                    int i16 = i11;
                                    int iMin = Math.min(size, i16);
                                    int i17 = z7x.a[v7xVar4.ordinal()];
                                    if (i17 == 1) {
                                        i13 = ((znk) CollectionsKt.U(fhxVar.j("keyline_width", u8o.q))).S(e96.h(0, Integer.MAX_VALUE, 1, 1)).b;
                                    } else {
                                        if (i17 != 2) {
                                            k530.a();
                                            return null;
                                        }
                                        i13 = 0;
                                    }
                                    int iMax = (iMin - 1) * Math.max(fhxVar.N(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats), i13);
                                    long j = b96Var.a;
                                    int iH = (b96.h(j) - iMax) / iMin;
                                    if (size > i16) {
                                        int i112 = (size + 1) / 2;
                                        listJ = iz4.j(Integer.valueOf(i112), Integer.valueOf(size - i112));
                                    } else {
                                        if (!arrayList.isEmpty()) {
                                            Iterator it2 = arrayList.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (((Number) it2.next()).intValue() > iH) {
                                                        int i113 = (size + 1) / 2;
                                                        listJ = iz4.j(Integer.valueOf(i113), Integer.valueOf(size - i113));
                                                    }
                                                }
                                            }
                                        }
                                        listJ = a.c(Integer.valueOf(size));
                                    }
                                    final int i20 = listJ.size() == 1 ? i13 : 0;
                                    List list2 = listJ;
                                    final ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        int iIntValue = ((Number) it3.next()).intValue();
                                        arrayList2.add(Integer.valueOf((b96.h(j) - ((iIntValue - 1) * i20)) / iIntValue));
                                    }
                                    final ArrayList arrayList3 = new ArrayList();
                                    cls clsVar = new cls();
                                    Iterator it4 = list2.iterator();
                                    int i21 = 0;
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        int i22 = i21 + 1;
                                        if (i21 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        IntRange intRangeL = ixr.l(i14, ((Number) next).intValue());
                                        ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                                        Iterator it5 = intRangeL.iterator();
                                        while (((oug) it5).d) {
                                            ((hug) it5).nextInt();
                                            Iterator it6 = it4;
                                            List list3 = list;
                                            Iterator it7 = it5;
                                            List listJ2 = fhxVar.j(fbu.f(clsVar.b, "final_item_"), new gh5(true, -800265597, new zmu((byte) 16, clsVar, (x89) list.get(clsVar.b), v7xVar4)));
                                            clsVar.b++;
                                            List list4 = listJ2;
                                            ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                            Iterator it8 = list4.iterator();
                                            while (it8.hasNext()) {
                                                znk znkVar = (znk) it8.next();
                                                int iIntValue2 = ((Number) arrayList2.get(i21)).intValue();
                                                if (iIntValue2 < 0) {
                                                    img.a("width must be >= 0");
                                                }
                                                Iterator it9 = it8;
                                                int i23 = i21;
                                                v7x v7xVar5 = v7xVar4;
                                                arrayList5.add(znkVar.S(e96.h(iIntValue2, iIntValue2, 0, Integer.MAX_VALUE)));
                                                it8 = it9;
                                                v7xVar4 = v7xVar5;
                                                i21 = i23;
                                            }
                                            arrayList4.add(arrayList5);
                                            it4 = it6;
                                            list = list3;
                                            it5 = it7;
                                        }
                                        arrayList3.add(jz4.r(arrayList4));
                                        i21 = i22;
                                        it4 = it4;
                                        i14 = 0;
                                    }
                                    v7x v7xVar6 = v7xVar4;
                                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
                                    Iterator it10 = arrayList3.iterator();
                                    while (it10.hasNext()) {
                                        Iterator it11 = ((List) it10.next()).iterator();
                                        if (it11.hasNext()) {
                                            numValueOf = Integer.valueOf(((jdq) it11.next()).c);
                                            while (it11.hasNext()) {
                                                Integer numValueOf2 = Integer.valueOf(((jdq) it11.next()).c);
                                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                                    numValueOf = numValueOf2;
                                                }
                                            }
                                        } else {
                                            numValueOf = null;
                                        }
                                        arrayList6.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                                    }
                                    int iD0 = CollectionsKt.D0(arrayList6);
                                    float f = fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
                                    int size2 = ((arrayList3.size() - 1) * fhxVar.N(f)) + iD0;
                                    final int iN = fhxVar.N(v7xVar6.m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats());
                                    int size3 = arrayList3.size();
                                    final ArrayList arrayList7 = new ArrayList(size3);
                                    int i24 = 0;
                                    while (i24 < size3) {
                                        IntRange intRangeL2 = ixr.l(1, ((Number) listJ.get(i24)).intValue());
                                        ArrayList arrayList8 = new ArrayList(jz4.q(10, intRangeL2));
                                        Iterator it12 = intRangeL2.iterator();
                                        while (((oug) it12).d) {
                                            float f2 = f;
                                            znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(d6e.l("divider_", i24, ((hug) it12).nextInt(), "_"), u8o.r));
                                            int iIntValue3 = ((Number) arrayList6.get(i24)).intValue();
                                            if (iIntValue3 < 0) {
                                                img.a("height must be >= 0");
                                            }
                                            List list5 = listJ;
                                            ArrayList arrayList9 = arrayList6;
                                            int i25 = size3;
                                            arrayList8.add(znkVar2.S(e96.h(0, Integer.MAX_VALUE, iIntValue3, iIntValue3)));
                                            size3 = i25;
                                            listJ = list5;
                                            arrayList6 = arrayList9;
                                            f = f2;
                                        }
                                        arrayList7.add(arrayList8);
                                        i24++;
                                        listJ = listJ;
                                    }
                                    final float f3 = f;
                                    final ArrayList arrayList10 = arrayList6;
                                    return ook.w0(fhxVar, b96.h(j), size2, new Function1() { // from class: w7x
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            idq idqVar = (idq) obj3;
                                            idqVar.getClass();
                                            int i26 = 0;
                                            int iN2 = 0;
                                            for (Object obj4 : arrayList3) {
                                                int i27 = i26 + 1;
                                                if (i26 < 0) {
                                                    iz4.p();
                                                    throw null;
                                                }
                                                int iIntValue4 = ((Number) arrayList2.get(i26)).intValue();
                                                int i28 = 0;
                                                int i29 = 0;
                                                for (Object obj5 : (List) obj4) {
                                                    int i30 = i28 + 1;
                                                    if (i28 < 0) {
                                                        iz4.p();
                                                        throw null;
                                                    }
                                                    idqVar.r((jdq) obj5, i29, iN2, 0.0f);
                                                    jdq jdqVar = (jdq) CollectionsKt.W(i28, (List) arrayList7.get(i26));
                                                    int i31 = i20;
                                                    if (jdqVar != null) {
                                                        idqVar.r(jdqVar, i31 > 0 ? i29 + iIntValue4 : ((i29 + iIntValue4) - iN) - jdqVar.b, iN2, 0.0f);
                                                    }
                                                    i29 += i31 + iIntValue4;
                                                    i28 = i30;
                                                }
                                                iN2 += idqVar.N(f3) + ((Number) arrayList10.get(i26)).intValue();
                                                i26 = i27;
                                            }
                                            return Unit.a;
                                        }
                                    });
                                }
                                Object next2 = it.next();
                                int i26 = i15 + 1;
                                if (i15 < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                List listJ3 = fhxVar.j(fbu.f(i15, "measure_"), new gh5(true, -264119808, new nko((x89) next2, i15, v7xVar4)));
                                ArrayList arrayList11 = new ArrayList(jz4.q(10, listJ3));
                                Iterator it13 = listJ3.iterator();
                                while (it13.hasNext()) {
                                    arrayList11.add(((znk) it13.next()).S(e96.b(0, 0, 0, 0, 15)));
                                }
                                Iterator it14 = arrayList11.iterator();
                                if (it14.hasNext()) {
                                    Integer numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                    while (true) {
                                        num = numValueOf3;
                                        do {
                                            if (!it14.hasNext()) {
                                                break;
                                            }
                                            numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                        } while (num.compareTo(numValueOf3) >= 0);
                                    }
                                } else {
                                    num = null;
                                }
                                arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
                                i15 = i26;
                            }
                        }
                    };
                    wceVar.R0(objO0);
                }
                jq6.k(o7lVarJ2, (Function2) objO0, wceVar, 0, 0);
                o7lVar3 = o7lVar4;
                i10 = i11;
                v7xVar2 = v7xVar3;
            } else {
                wceVar.w0();
                v7xVar2 = v7xVar;
                o7lVar3 = o7lVar2;
                i10 = i6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: y7x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        s2j.A(i99Var, o7lVar3, i10, v7xVar2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 384;
        i6 = i;
        i8 = i3 & 8;
        if (i8 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (v7xVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = v7xVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i4 |= i9;
        }
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i12 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                i11 = 4;
            } else {
                i11 = i6;
            }
            if (i8 != 0) {
                v7xVar3 = v7x.Default;
            } else {
                v7xVar3 = v7xVar;
            }
            tfgVar = i99Var.a;
            fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats();
            fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats = v7xVar3.m656getVerticalSpacingD9Ej5fM$shared_details_ui_stats();
            o7l o7lVarJ3 = ut3.J0(phw.e(o7lVar4, 1.0f), 0.0f, 0.0f, 0.0f, v7xVar3.m652getBottomPaddingD9Ej5fM$shared_details_ui_stats(), 7);
            boolean zH4 = wceVar.h(tfgVar);
            if ((i4 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            zE = zH4 | z2 | ((i4 & 896) == 256) | wceVar.e(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats) | wceVar.e(fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats);
            objO0 = wceVar.o0();
            if (zE) {
                objO0 = new Function2() { // from class: x7x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i13;
                        List listJ;
                        Integer numValueOf;
                        Integer num;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        fhxVar.getClass();
                        tfg tfgVar2 = tfgVar;
                        List list = tfgVar2.b;
                        int size = list.size();
                        int i14 = 0;
                        if (size == 0) {
                            return ook.w0(fhxVar, 0, 0, new o0x((byte) 17));
                        }
                        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                        Iterator it = list.iterator();
                        int i15 = 0;
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            v7x v7xVar4 = v7xVar3;
                            if (!zHasNext) {
                                int i16 = i11;
                                int iMin = Math.min(size, i16);
                                int i17 = z7x.a[v7xVar4.ordinal()];
                                if (i17 == 1) {
                                    i13 = ((znk) CollectionsKt.U(fhxVar.j("keyline_width", u8o.q))).S(e96.h(0, Integer.MAX_VALUE, 1, 1)).b;
                                } else {
                                    if (i17 != 2) {
                                        k530.a();
                                        return null;
                                    }
                                    i13 = 0;
                                }
                                int iMax = (iMin - 1) * Math.max(fhxVar.N(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats), i13);
                                long j = b96Var.a;
                                int iH = (b96.h(j) - iMax) / iMin;
                                if (size > i16) {
                                    int i113 = (size + 1) / 2;
                                    listJ = iz4.j(Integer.valueOf(i113), Integer.valueOf(size - i113));
                                } else {
                                    if (!arrayList.isEmpty()) {
                                        Iterator it2 = arrayList.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (((Number) it2.next()).intValue() > iH) {
                                                    int i114 = (size + 1) / 2;
                                                    listJ = iz4.j(Integer.valueOf(i114), Integer.valueOf(size - i114));
                                                }
                                            }
                                        }
                                    }
                                    listJ = a.c(Integer.valueOf(size));
                                }
                                final int i20 = listJ.size() == 1 ? i13 : 0;
                                List list2 = listJ;
                                final ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    int iIntValue = ((Number) it3.next()).intValue();
                                    arrayList2.add(Integer.valueOf((b96.h(j) - ((iIntValue - 1) * i20)) / iIntValue));
                                }
                                final ArrayList arrayList3 = new ArrayList();
                                cls clsVar = new cls();
                                Iterator it4 = list2.iterator();
                                int i21 = 0;
                                while (it4.hasNext()) {
                                    Object next = it4.next();
                                    int i22 = i21 + 1;
                                    if (i21 < 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    IntRange intRangeL = ixr.l(i14, ((Number) next).intValue());
                                    ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                                    Iterator it5 = intRangeL.iterator();
                                    while (((oug) it5).d) {
                                        ((hug) it5).nextInt();
                                        Iterator it6 = it4;
                                        List list3 = list;
                                        Iterator it7 = it5;
                                        List listJ2 = fhxVar.j(fbu.f(clsVar.b, "final_item_"), new gh5(true, -800265597, new zmu((byte) 16, clsVar, (x89) list.get(clsVar.b), v7xVar4)));
                                        clsVar.b++;
                                        List list4 = listJ2;
                                        ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                        Iterator it8 = list4.iterator();
                                        while (it8.hasNext()) {
                                            znk znkVar = (znk) it8.next();
                                            int iIntValue2 = ((Number) arrayList2.get(i21)).intValue();
                                            if (iIntValue2 < 0) {
                                                img.a("width must be >= 0");
                                            }
                                            Iterator it9 = it8;
                                            int i23 = i21;
                                            v7x v7xVar5 = v7xVar4;
                                            arrayList5.add(znkVar.S(e96.h(iIntValue2, iIntValue2, 0, Integer.MAX_VALUE)));
                                            it8 = it9;
                                            v7xVar4 = v7xVar5;
                                            i21 = i23;
                                        }
                                        arrayList4.add(arrayList5);
                                        it4 = it6;
                                        list = list3;
                                        it5 = it7;
                                    }
                                    arrayList3.add(jz4.r(arrayList4));
                                    i21 = i22;
                                    it4 = it4;
                                    i14 = 0;
                                }
                                v7x v7xVar6 = v7xVar4;
                                ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
                                Iterator it10 = arrayList3.iterator();
                                while (it10.hasNext()) {
                                    Iterator it11 = ((List) it10.next()).iterator();
                                    if (it11.hasNext()) {
                                        numValueOf = Integer.valueOf(((jdq) it11.next()).c);
                                        while (it11.hasNext()) {
                                            Integer numValueOf2 = Integer.valueOf(((jdq) it11.next()).c);
                                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                                numValueOf = numValueOf2;
                                            }
                                        }
                                    } else {
                                        numValueOf = null;
                                    }
                                    arrayList6.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                                }
                                int iD0 = CollectionsKt.D0(arrayList6);
                                float f = fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
                                int size2 = ((arrayList3.size() - 1) * fhxVar.N(f)) + iD0;
                                final int iN = fhxVar.N(v7xVar6.m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats());
                                int size3 = arrayList3.size();
                                final ArrayList arrayList7 = new ArrayList(size3);
                                int i24 = 0;
                                while (i24 < size3) {
                                    IntRange intRangeL2 = ixr.l(1, ((Number) listJ.get(i24)).intValue());
                                    ArrayList arrayList8 = new ArrayList(jz4.q(10, intRangeL2));
                                    Iterator it12 = intRangeL2.iterator();
                                    while (((oug) it12).d) {
                                        float f2 = f;
                                        znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(d6e.l("divider_", i24, ((hug) it12).nextInt(), "_"), u8o.r));
                                        int iIntValue3 = ((Number) arrayList6.get(i24)).intValue();
                                        if (iIntValue3 < 0) {
                                            img.a("height must be >= 0");
                                        }
                                        List list5 = listJ;
                                        ArrayList arrayList9 = arrayList6;
                                        int i25 = size3;
                                        arrayList8.add(znkVar2.S(e96.h(0, Integer.MAX_VALUE, iIntValue3, iIntValue3)));
                                        size3 = i25;
                                        listJ = list5;
                                        arrayList6 = arrayList9;
                                        f = f2;
                                    }
                                    arrayList7.add(arrayList8);
                                    i24++;
                                    listJ = listJ;
                                }
                                final float f3 = f;
                                final ArrayList arrayList10 = arrayList6;
                                return ook.w0(fhxVar, b96.h(j), size2, new Function1() { // from class: w7x
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        idq idqVar = (idq) obj3;
                                        idqVar.getClass();
                                        int i26 = 0;
                                        int iN2 = 0;
                                        for (Object obj4 : arrayList3) {
                                            int i27 = i26 + 1;
                                            if (i26 < 0) {
                                                iz4.p();
                                                throw null;
                                            }
                                            int iIntValue4 = ((Number) arrayList2.get(i26)).intValue();
                                            int i28 = 0;
                                            int i29 = 0;
                                            for (Object obj5 : (List) obj4) {
                                                int i30 = i28 + 1;
                                                if (i28 < 0) {
                                                    iz4.p();
                                                    throw null;
                                                }
                                                idqVar.r((jdq) obj5, i29, iN2, 0.0f);
                                                jdq jdqVar = (jdq) CollectionsKt.W(i28, (List) arrayList7.get(i26));
                                                int i31 = i20;
                                                if (jdqVar != null) {
                                                    idqVar.r(jdqVar, i31 > 0 ? i29 + iIntValue4 : ((i29 + iIntValue4) - iN) - jdqVar.b, iN2, 0.0f);
                                                }
                                                i29 += i31 + iIntValue4;
                                                i28 = i30;
                                            }
                                            iN2 += idqVar.N(f3) + ((Number) arrayList10.get(i26)).intValue();
                                            i26 = i27;
                                        }
                                        return Unit.a;
                                    }
                                });
                            }
                            Object next2 = it.next();
                            int i26 = i15 + 1;
                            if (i15 < 0) {
                                iz4.p();
                                throw null;
                            }
                            List listJ3 = fhxVar.j(fbu.f(i15, "measure_"), new gh5(true, -264119808, new nko((x89) next2, i15, v7xVar4)));
                            ArrayList arrayList11 = new ArrayList(jz4.q(10, listJ3));
                            Iterator it13 = listJ3.iterator();
                            while (it13.hasNext()) {
                                arrayList11.add(((znk) it13.next()).S(e96.b(0, 0, 0, 0, 15)));
                            }
                            Iterator it14 = arrayList11.iterator();
                            if (it14.hasNext()) {
                                Integer numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                while (true) {
                                    num = numValueOf3;
                                    do {
                                        if (!it14.hasNext()) {
                                            break;
                                        }
                                        numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                    } while (num.compareTo(numValueOf3) >= 0);
                                }
                            } else {
                                num = null;
                            }
                            arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
                            i15 = i26;
                        }
                    }
                };
                wceVar.R0(objO0);
            } else {
                objO0 = new Function2() { // from class: x7x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i13;
                        List listJ;
                        Integer numValueOf;
                        Integer num;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        fhxVar.getClass();
                        tfg tfgVar2 = tfgVar;
                        List list = tfgVar2.b;
                        int size = list.size();
                        int i14 = 0;
                        if (size == 0) {
                            return ook.w0(fhxVar, 0, 0, new o0x((byte) 17));
                        }
                        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                        Iterator it = list.iterator();
                        int i15 = 0;
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            v7x v7xVar4 = v7xVar3;
                            if (!zHasNext) {
                                int i16 = i11;
                                int iMin = Math.min(size, i16);
                                int i17 = z7x.a[v7xVar4.ordinal()];
                                if (i17 == 1) {
                                    i13 = ((znk) CollectionsKt.U(fhxVar.j("keyline_width", u8o.q))).S(e96.h(0, Integer.MAX_VALUE, 1, 1)).b;
                                } else {
                                    if (i17 != 2) {
                                        k530.a();
                                        return null;
                                    }
                                    i13 = 0;
                                }
                                int iMax = (iMin - 1) * Math.max(fhxVar.N(fM654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats), i13);
                                long j = b96Var.a;
                                int iH = (b96.h(j) - iMax) / iMin;
                                if (size > i16) {
                                    int i114 = (size + 1) / 2;
                                    listJ = iz4.j(Integer.valueOf(i114), Integer.valueOf(size - i114));
                                } else {
                                    if (!arrayList.isEmpty()) {
                                        Iterator it2 = arrayList.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (((Number) it2.next()).intValue() > iH) {
                                                    int i115 = (size + 1) / 2;
                                                    listJ = iz4.j(Integer.valueOf(i115), Integer.valueOf(size - i115));
                                                }
                                            }
                                        }
                                    }
                                    listJ = a.c(Integer.valueOf(size));
                                }
                                final int i20 = listJ.size() == 1 ? i13 : 0;
                                List list2 = listJ;
                                final ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    int iIntValue = ((Number) it3.next()).intValue();
                                    arrayList2.add(Integer.valueOf((b96.h(j) - ((iIntValue - 1) * i20)) / iIntValue));
                                }
                                final ArrayList arrayList3 = new ArrayList();
                                cls clsVar = new cls();
                                Iterator it4 = list2.iterator();
                                int i21 = 0;
                                while (it4.hasNext()) {
                                    Object next = it4.next();
                                    int i22 = i21 + 1;
                                    if (i21 < 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    IntRange intRangeL = ixr.l(i14, ((Number) next).intValue());
                                    ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                                    Iterator it5 = intRangeL.iterator();
                                    while (((oug) it5).d) {
                                        ((hug) it5).nextInt();
                                        Iterator it6 = it4;
                                        List list3 = list;
                                        Iterator it7 = it5;
                                        List listJ2 = fhxVar.j(fbu.f(clsVar.b, "final_item_"), new gh5(true, -800265597, new zmu((byte) 16, clsVar, (x89) list.get(clsVar.b), v7xVar4)));
                                        clsVar.b++;
                                        List list4 = listJ2;
                                        ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                        Iterator it8 = list4.iterator();
                                        while (it8.hasNext()) {
                                            znk znkVar = (znk) it8.next();
                                            int iIntValue2 = ((Number) arrayList2.get(i21)).intValue();
                                            if (iIntValue2 < 0) {
                                                img.a("width must be >= 0");
                                            }
                                            Iterator it9 = it8;
                                            int i23 = i21;
                                            v7x v7xVar5 = v7xVar4;
                                            arrayList5.add(znkVar.S(e96.h(iIntValue2, iIntValue2, 0, Integer.MAX_VALUE)));
                                            it8 = it9;
                                            v7xVar4 = v7xVar5;
                                            i21 = i23;
                                        }
                                        arrayList4.add(arrayList5);
                                        it4 = it6;
                                        list = list3;
                                        it5 = it7;
                                    }
                                    arrayList3.add(jz4.r(arrayList4));
                                    i21 = i22;
                                    it4 = it4;
                                    i14 = 0;
                                }
                                v7x v7xVar6 = v7xVar4;
                                ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
                                Iterator it10 = arrayList3.iterator();
                                while (it10.hasNext()) {
                                    Iterator it11 = ((List) it10.next()).iterator();
                                    if (it11.hasNext()) {
                                        numValueOf = Integer.valueOf(((jdq) it11.next()).c);
                                        while (it11.hasNext()) {
                                            Integer numValueOf2 = Integer.valueOf(((jdq) it11.next()).c);
                                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                                numValueOf = numValueOf2;
                                            }
                                        }
                                    } else {
                                        numValueOf = null;
                                    }
                                    arrayList6.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                                }
                                int iD0 = CollectionsKt.D0(arrayList6);
                                float f = fM656getVerticalSpacingD9Ej5fM$shared_details_ui_stats;
                                int size2 = ((arrayList3.size() - 1) * fhxVar.N(f)) + iD0;
                                final int iN = fhxVar.N(v7xVar6.m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats());
                                int size3 = arrayList3.size();
                                final ArrayList arrayList7 = new ArrayList(size3);
                                int i24 = 0;
                                while (i24 < size3) {
                                    IntRange intRangeL2 = ixr.l(1, ((Number) listJ.get(i24)).intValue());
                                    ArrayList arrayList8 = new ArrayList(jz4.q(10, intRangeL2));
                                    Iterator it12 = intRangeL2.iterator();
                                    while (((oug) it12).d) {
                                        float f2 = f;
                                        znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(d6e.l("divider_", i24, ((hug) it12).nextInt(), "_"), u8o.r));
                                        int iIntValue3 = ((Number) arrayList6.get(i24)).intValue();
                                        if (iIntValue3 < 0) {
                                            img.a("height must be >= 0");
                                        }
                                        List list5 = listJ;
                                        ArrayList arrayList9 = arrayList6;
                                        int i25 = size3;
                                        arrayList8.add(znkVar2.S(e96.h(0, Integer.MAX_VALUE, iIntValue3, iIntValue3)));
                                        size3 = i25;
                                        listJ = list5;
                                        arrayList6 = arrayList9;
                                        f = f2;
                                    }
                                    arrayList7.add(arrayList8);
                                    i24++;
                                    listJ = listJ;
                                }
                                final float f3 = f;
                                final ArrayList arrayList10 = arrayList6;
                                return ook.w0(fhxVar, b96.h(j), size2, new Function1() { // from class: w7x
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        idq idqVar = (idq) obj3;
                                        idqVar.getClass();
                                        int i26 = 0;
                                        int iN2 = 0;
                                        for (Object obj4 : arrayList3) {
                                            int i27 = i26 + 1;
                                            if (i26 < 0) {
                                                iz4.p();
                                                throw null;
                                            }
                                            int iIntValue4 = ((Number) arrayList2.get(i26)).intValue();
                                            int i28 = 0;
                                            int i29 = 0;
                                            for (Object obj5 : (List) obj4) {
                                                int i30 = i28 + 1;
                                                if (i28 < 0) {
                                                    iz4.p();
                                                    throw null;
                                                }
                                                idqVar.r((jdq) obj5, i29, iN2, 0.0f);
                                                jdq jdqVar = (jdq) CollectionsKt.W(i28, (List) arrayList7.get(i26));
                                                int i31 = i20;
                                                if (jdqVar != null) {
                                                    idqVar.r(jdqVar, i31 > 0 ? i29 + iIntValue4 : ((i29 + iIntValue4) - iN) - jdqVar.b, iN2, 0.0f);
                                                }
                                                i29 += i31 + iIntValue4;
                                                i28 = i30;
                                            }
                                            iN2 += idqVar.N(f3) + ((Number) arrayList10.get(i26)).intValue();
                                            i26 = i27;
                                        }
                                        return Unit.a;
                                    }
                                });
                            }
                            Object next2 = it.next();
                            int i26 = i15 + 1;
                            if (i15 < 0) {
                                iz4.p();
                                throw null;
                            }
                            List listJ3 = fhxVar.j(fbu.f(i15, "measure_"), new gh5(true, -264119808, new nko((x89) next2, i15, v7xVar4)));
                            ArrayList arrayList11 = new ArrayList(jz4.q(10, listJ3));
                            Iterator it13 = listJ3.iterator();
                            while (it13.hasNext()) {
                                arrayList11.add(((znk) it13.next()).S(e96.b(0, 0, 0, 0, 15)));
                            }
                            Iterator it14 = arrayList11.iterator();
                            if (it14.hasNext()) {
                                Integer numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                while (true) {
                                    num = numValueOf3;
                                    do {
                                        if (!it14.hasNext()) {
                                            break;
                                        }
                                        numValueOf3 = Integer.valueOf(((jdq) it14.next()).b);
                                    } while (num.compareTo(numValueOf3) >= 0);
                                }
                            } else {
                                num = null;
                            }
                            arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
                            i15 = i26;
                        }
                    }
                };
                wceVar.R0(objO0);
            }
            jq6.k(o7lVarJ3, (Function2) objO0, wceVar, 0, 0);
            o7lVar3 = o7lVar4;
            i10 = i11;
            v7xVar2 = v7xVar3;
        } else {
            wceVar.w0();
            v7xVar2 = v7xVar;
            o7lVar3 = o7lVar2;
            i10 = i6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: y7x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s2j.A(i99Var, o7lVar3, i10, v7xVar2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void B(srx srxVar, o7l o7lVar, rk5 rk5Var, int i) {
        srxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1111791501);
        int i2 = (wceVar.h(srxVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_conditions_weather_sheet_sun_and_moon_section_title);
            riy riyVar = riy.Size300;
            float f = y29.E;
            l7l l7lVar = l7l.b;
            vlfVar.y(bpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            t2j.z(srxVar, phw.e(l7lVar, 1.0f), wceVar, (i2 & 14) | 48);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new orx(srxVar, o7lVar, i);
        }
    }

    public static final void C(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1899416947);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l7l.b) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(1239647746, wceVar, new xhw((byte) 14)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, (byte) 15);
        }
    }

    public static final void D(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1115491175);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l7l.b) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(1922408782, wceVar, new xhw(HttpConstants.CR)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, (byte) 14);
        }
    }

    public static final void E(ogy ogyVar, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        ogyVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1809504785);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ogyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(1701643644, wceVar, new ahy(ogyVar, function0, function1, o7lVar)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) ogyVar, function0, (b4e) function1, (Object) o7lVar, i, (byte) 18);
        }
    }

    public static final void F(String str, final Function1 function1, final Function0 function0, final kmd kmdVar, final vmd vmdVar, final Function1 function2, final long j, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar;
        final String str2 = str;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-775631833);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(str2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar2.h(kmdVar) : wceVar2.j(kmdVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(vmdVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.g(j) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 599187) != 599186)) {
            Object[] objArr = new Object[0];
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new usa(str2, (byte) 5);
                wceVar2.R0(objO0);
            }
            uhl uhlVarJ0 = al6.J0(objArr, vly.d, (Function0) objO0, wceVar2, 0);
            uhlVarJ0.setValue(vly.b((vly) uhlVarJ0.getValue(), str2, 0L, 6));
            o7l o7lVarV = phw.v(phw.x(ga20.m(ln1.q0(l7l.b, -16.0f, 0.0f, 2), 0.0f), 3), 1);
            boolean z2 = (458752 & i2) == 131072;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new dep(function2, (byte) 19);
                wceVar2.R0(objO1);
            }
            o7l o7lVarH = p45.H(uq50.T(o7lVarV, (Function1) objO1), vmdVar);
            vly vlyVar = (vly) uhlVarJ0.getValue();
            mx8 mx8Var = zfx.a;
            long jD = l29.d.d(wceVar2);
            long jD2 = c29.d.d(wceVar2);
            long jD3 = c09.d.d(wceVar2);
            long jD4 = d29.d.d(wceVar2);
            d19 d19Var = d19.d;
            mr8 mr8VarL = ofj.L(jD, jD2, j, jD3, jD4, d19Var.d(wceVar2), d19Var.d(wceVar2), d19Var.d(wceVar2), wceVar2, 2064256);
            tiy tiyVar = tiy.Size200;
            f39 f39Var = f39.LineHeightExtraLoose;
            ((uat) tiyVar.getFontStyle().getFont()).getClass();
            grd grdVar = ((uat) tiyVar.getFontStyle().getFont()).b;
            kqd kqdVarZ = hzg.Z(tiyVar.getFontStyle().getFont());
            long jK0 = al6.k0(wceVar2, tiyVar.getSize());
            long jK1 = al6.k0(wceVar2, tiyVar.getSize());
            float fC = qoy.c(f39Var.m407getValueXSAIIZE());
            roy.a(jK1);
            ioy ioyVar = new ioy(0L, jK0, grdVar, new crd(0), kqdVarZ, 0L, null, 0, roy.l(jK1 & 1095216660480L, qoy.c(jK1) * fC), null, null, 0, 16646097);
            fih fihVar = new fih(2, 0, 3, 118);
            boolean z3 = ((i2 & 896) == 256) | ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && wceVar2.j(kmdVar)));
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new j2v(kmdVar, function0, (byte) 1);
                wceVar2.R0(objO2);
            }
            dih dihVar = new dih(null, null, null, (Function1) objO2, 47);
            boolean zH = wceVar2.h(uhlVarJ0) | (i3 == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                str2 = str;
                objO3 = new k2v(uhlVarJ0, str2, function1, (byte) 1);
                wceVar2.R0(objO3);
            } else {
                str2 = str;
            }
            wceVar = wceVar2;
            j740.l(vlyVar, (Function1) objO3, o7lVarH, false, ioyVar, null, null, fihVar, dihVar, true, 0, 0, null, mr8VarL, wceVar, 0, 495576);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: v6v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    s2j.F(str2, function1, function0, kmdVar, vmdVar, function2, j, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void G(final k6z k6zVar, final Function1 function1, final zyu zyuVar, o7l o7lVar, rk5 rk5Var, final int i) {
        k6z k6zVar2;
        wce wceVar;
        final o7l o7lVar2;
        f6s f6sVarE;
        Function2 function2;
        k6zVar.getClass();
        function1.getClass();
        zyuVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1789993633);
        byte b = 2;
        byte b2 = 16;
        int i2 = i | (wceVar2.h(k6zVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.h(zyuVar) ? 256 : 128) | 3072;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean zIsEmpty = k6zVar.a.b.isEmpty();
            final l7l l7lVar = l7l.b;
            if (zIsEmpty) {
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b3 = 0;
                function2 = new Function2(k6zVar, function1, zyuVar, l7lVar, i, b3) { // from class: x5z
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ k6z c;
                    public final /* synthetic */ Function1 d;
                    public final /* synthetic */ zyu e;
                    public final /* synthetic */ o7l f;

                    {
                        this.b = b3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(1);
                                s2j.G(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(1);
                                s2j.G(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                k6zVar2 = k6zVar;
                Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                Object objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new al5();
                    wceVar2.R0(objO0);
                }
                al5 al5Var = (al5) objO0;
                boolean zJ = wceVar2.j(al5Var);
                Object objO1 = wceVar2.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new lqw(al5Var, b2);
                    wceVar2.R0(objO1);
                }
                isg.f(al5Var, (Function1) objO1, wceVar2);
                els elsVar = new els();
                Object objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO2);
                }
                to6 to6Var = (to6) objO2;
                Object objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = b.b(0);
                    wceVar2.R0(objO3);
                }
                hqw hqwVar = (hqw) objO3;
                rck rckVar = new rck(elsVar, (byte) 1);
                int i3 = i2 & SyslogConstants.LOG_ALERT;
                boolean z = i3 == 32;
                Object objO4 = wceVar2.o0();
                if (z || objO4 == pk5Var) {
                    objO4 = new vlx(function1, (byte) 21);
                    wceVar2.R0(objO4);
                }
                Function0 function0 = (Function0) objO4;
                function0.getClass();
                o7l o7lVarP = e78.p(l7lVar, new uli(rckVar, function0, b));
                boolean zJ2 = wceVar2.j(al5Var) | (i3 == 32) | ((i2 & 896) == 256) | wceVar2.j(to6Var);
                Object objO5 = wceVar2.o0();
                if (zJ2 || objO5 == pk5Var) {
                    lb lbVar = new lb((Object) al5Var, function1, (Object) zyuVar, (Object) hqwVar, (Object) to6Var, (byte) 21);
                    wceVar2.R0(lbVar);
                    objO5 = lbVar;
                }
                y3e y3eVar = (y3e) objO5;
                Object objO6 = wceVar2.o0();
                if (objO6 == pk5Var) {
                    objO6 = new fmy(HttpConstants.CR);
                    wceVar2.R0(objO6);
                }
                wceVar = wceVar2;
                uwm.d(y3eVar, o7lVarP, (Function1) objO6, null, new y5z(k6zVar2, context, elsVar, (byte) 1), wceVar, 384);
                o7lVar2 = l7lVar;
            }
            f6sVarE.d = function2;
        }
        k6zVar2 = k6zVar;
        wceVar = wceVar2;
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b4 = 1;
            final k6z k6zVar3 = k6zVar2;
            function2 = new Function2(k6zVar3, function1, zyuVar, o7lVar2, i, b4) { // from class: x5z
                public final /* synthetic */ byte b;
                public final /* synthetic */ k6z c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ zyu e;
                public final /* synthetic */ o7l f;

                {
                    this.b = b4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1);
                            s2j.G(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(1);
                            s2j.G(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void H(b200 b200Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        pow powVar;
        uhl uhlVar;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-85501306);
        int i2 = i | (wceVar2.j(b200Var) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new pow();
                wceVar2.R0(objO0);
            }
            pow powVar2 = (pow) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlf.t);
                wceVar2.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            boolean z = ((i2 & 14) == 4 || wceVar2.j(b200Var)) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO2 = wceVar2.o0();
            if (z || objO2 == pk5Var) {
                powVar = powVar2;
                uhlVar = uhlVar2;
                wxo wxoVar = new wxo((Object) b200Var, (Object) powVar, (Object) function0, (Object) uhlVar, (Continuation) null, (byte) 16);
                wceVar2.R0(wxoVar);
                objO2 = wxoVar;
            } else {
                powVar = powVar2;
                uhlVar = uhlVar2;
            }
            b200 b200Var2 = b200.f;
            isg.m(powVar, b200Var, (Function2) objO2, wceVar2);
            wceVar = wceVar2;
            ln1.e(powVar, o7lVar, szr.K(-509865511, wceVar2, new ay2(uhlVar, (byte) 3)), wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 390, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(b200Var, function0, o7lVar, i, (byte) 17);
        }
    }

    public static final void I(pnq pnqVar, o7l o7lVar, Function1 function1, Function1 function2, Function2 function3, Function1 function4, rk5 rk5Var, int i) {
        int i2;
        Function1 function5;
        Function2 function6;
        o7l o7lVar2;
        l7l l7lVar;
        l7l l7lVar2;
        boolean z;
        pnqVar.getClass();
        List listF0 = pnqVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-20515841);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pnqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function5 = function2;
            i3 |= wceVar.j(function5) ? 2048 : 1024;
        } else {
            function5 = function2;
        }
        if ((i & 24576) == 0) {
            function6 = function3;
            i3 |= wceVar.j(function6) ? 16384 : 8192;
        } else {
            function6 = function3;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            boolean zIsEmpty = listF0.isEmpty();
            l7l l7lVar3 = l7l.b;
            if (zIsEmpty) {
                l7lVar = l7lVar3;
                wceVar.F0(-1300921405);
                wceVar.w(false);
            } else {
                wceVar.F0(-1301605637);
                int i4 = i3 >> 3;
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, l7lVar3);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                if (pnqVar.c) {
                    wceVar.F0(960899474);
                    l7lVar2 = l7lVar3;
                    z = false;
                    jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                    wceVar.w(false);
                } else {
                    l7lVar2 = l7lVar3;
                    z = false;
                    wceVar.F0(960960978);
                    wceVar.w(false);
                }
                e78.d(wceVar, phw.g(l7lVar2, 48.0f));
                l7lVar = l7lVar2;
                vlf.u.y(new bpy(R.string.poi_page_top_trails), ut3.H0(l7lVar2, y29.G, 0.0f, 2), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                wceVar = wceVar;
                wceVar.F0(-1215915853);
                if (!pnqVar.b) {
                    listF0 = CollectionsKt.F0(5, listF0);
                }
                Iterator it = listF0.iterator();
                while (it.hasNext()) {
                    K((yhz) it.next(), function5, function6, function4, wceVar, (i3 >> 6) & 8176);
                    function5 = function2;
                    function6 = function3;
                }
                wceVar.w(z);
                J(pnqVar, function1, wceVar, (i3 & 14) | (i4 & SyslogConstants.LOG_ALERT));
                wceVar.w(true);
                wceVar.w(z);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) pnqVar, (Object) o7lVar2, (Object) function1, (Object) function2, (Object) function3, (Object) function4, i, (byte) 19);
        }
    }

    public static final void J(pnq pnqVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1462042753);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pnqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            L(pnqVar, function1, wceVar, i2 & 126);
            e78.d(wceVar, phw.g(l7l.b, 48.0f));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pm00(pnqVar, function1, i, b);
        }
    }

    public static final void K(yhz yhzVar, Function1 function1, Function2 function2, Function1 function3, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1294249000);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(yhzVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function3) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(l7lVar, f, 20.0f);
            int i3 = i2 & 14;
            boolean z = ((i2 & SyslogConstants.LOG_ALERT) == 32) | (i3 == 4);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new n3b(function1, yhzVar, (byte) 6);
                wceVar2.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = ((i2 & 896) == 256) | (i3 == 4);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new o3b(function2, yhzVar, (byte) 2);
                wceVar2.R0(objO1);
            }
            Function0 function4 = (Function0) objO1;
            boolean z3 = ((i2 & 7168) == 2048) | (i3 == 4);
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new n3b(function3, yhzVar, (byte) 7);
                wceVar2.R0(objO2);
            }
            waj.C(yhzVar, o7lVarG0, function0, function4, (Function0) objO2, wceVar2, i3, 0);
            jy9.t.D(ut3.H0(phw.e(l7lVar, 1.0f), f, 0.0f, 2), null, 0.0f, wceVar2, 0, 6);
            wceVar = wceVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) yhzVar, (Object) function1, (Object) function2, (Object) function3, i, (byte) 21);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void L(pnq pnqVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        byte b;
        boolean z;
        boolean z2;
        jy9 jy9Var = jy9.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2080468102);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pnqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b = 0;
            wceVar.w0();
        } else if (pnqVar.d) {
            wceVar.F0(-1447630436);
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, 28.0f));
            boolean z3 = pnqVar.b;
            pk5 pk5Var = qk5.a;
            if (z3) {
                wceVar.F0(-1447521347);
                o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2);
                int i3 = i2;
                bpy bpyVar = new bpy(R.string.expandable_text_less);
                z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new itz(function1, (byte) 28);
                    wceVar.R0(objO0);
                }
                z = false;
                jy9Var.y(bpyVar, null, (Function0) objO0, o7lVarH0, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                wceVar.w(false);
            } else {
                int i4 = i2;
                z = false;
                wceVar.F0(-1447152354);
                o7l o7lVarH1 = ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2);
                bpy bpyVar2 = new bpy(R.string.expandable_text_more);
                z2 = (i4 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new itz(function1, (byte) 29);
                    wceVar.R0(objO1);
                }
                jy9Var.y(bpyVar2, null, (Function0) objO1, o7lVarH1, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                wceVar.w(false);
            }
            wceVar.w(z);
            b = z;
        } else {
            b = 0;
            wceVar.F0(-1446830884);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pm00(pnqVar, function1, i, b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15 */
    public static final void M(fz20 fz20Var, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        int i2;
        l7l l7lVar;
        ?? r1;
        boolean z;
        ?? r12 = (wce) rk5Var;
        r12.H0(464213134);
        int i3 = (i & 6) == 0 ? i | (r12.h(fz20Var) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= r12.j(function1) ? 32 : 16;
        }
        byte b = 1;
        if (r12.t0(i3 & 1, (i3 & 19) != 18)) {
            cpy cpyVar = fz20Var.j;
            l7l l7lVar2 = l7l.b;
            if (cpyVar == null) {
                r12.F0(-421076579);
                r12.w(false);
            } else {
                r12.F0(-421076578);
                zvz.c(cpyVar, ut3.J0(ut3.H0(l7lVar2, y29.G, 0.0f, 2), 0.0f, y29.E, 0.0f, y29.D, 5), r12, 0);
                r12.w(false);
            }
            eq5 eq5Var = fz20Var.d;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            float f = y29.I;
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE, 0.0f, f2, 0.0f, f, 5), f2, 0.0f, 2);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO0 = r12.o0();
            pk5 pk5Var = qk5.a;
            Object obj = objO0;
            if (z2 || objO0 == pk5Var) {
                chy chyVar = new chy(function1, (byte) 23);
                r12.R0(chyVar);
                obj = chyVar;
            }
            coj.b(eq5Var, function1, oy2.L(o7lVarH0, true, 100, (Function1) obj), r12, i4);
            vws vwsVar = fz20Var.h;
            if (vwsVar == null) {
                r12.F0(-420149462);
                r12.w(false);
                i2 = i4;
                l7lVar = l7lVar2;
                r1 = 0;
            } else {
                r12.F0(-420149461);
                d(0, 1, r12, null);
                boolean zH = r12.h(vwsVar) | (i4 == 32);
                Object objO1 = r12.o0();
                Object obj2 = objO1;
                if (zH || objO1 == pk5Var) {
                    dhy dhyVar = new dhy(vwsVar, function1, b);
                    r12.R0(dhyVar);
                    obj2 = dhyVar;
                }
                Function0 function0 = (Function0) obj2;
                boolean z3 = i4 == 32;
                Object objO2 = r12.o0();
                Object obj3 = objO2;
                if (z3 || objO2 == pk5Var) {
                    chy chyVar2 = new chy(function1, (byte) 24);
                    r12.R0(chyVar2);
                    obj3 = chyVar2;
                }
                Function1 function3 = (Function1) obj3;
                boolean z4 = i4 == 32;
                Object objO3 = r12.o0();
                Object obj4 = objO3;
                if (z4 || objO3 == pk5Var) {
                    chy chyVar3 = new chy(function1, (byte) 25);
                    r12.R0(chyVar3);
                    obj4 = chyVar3;
                }
                Function1 function4 = (Function1) obj4;
                boolean z5 = i4 == 32;
                Object objO4 = r12.o0();
                Object obj5 = objO4;
                if (z5 || objO4 == pk5Var) {
                    do10 do10Var = new do10(function1, (byte) 6);
                    r12.R0(do10Var);
                    obj5 = do10Var;
                }
                Function0 function5 = (Function0) obj5;
                boolean z6 = i4 == 32;
                Object objO5 = r12.o0();
                Object obj6 = objO5;
                if (z6 || objO5 == pk5Var) {
                    chy chyVar4 = new chy(function1, (byte) 26);
                    r12.R0(chyVar4);
                    obj6 = chyVar4;
                }
                i2 = i4;
                l7lVar = l7lVar2;
                r1 = 0;
                gfj.w(vwsVar, function0, null, null, function3, function4, function5, null, (Function1) obj6, r12, 0, 140);
                r12.w(false);
            }
            l7l l7lVar3 = l7lVar;
            d(r1, r1, r12, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7));
            r12.F0(-567707466);
            for (v48 v48Var : fz20Var.e.b) {
                o7l o7lVarH1 = ut3.H0(ut3.J0(phw.e(l7lVar3, 1.0f), 0.0f, 0.0f, 0.0f, y29.I, 7), y29.G, 0.0f, 2);
                int i5 = (i2 == 32 ? 1 : r1) | (r12.h(v48Var) ? 1 : 0);
                Object objO6 = r12.o0();
                if (i5 != 0 || objO6 == pk5Var) {
                    z = true;
                    objO6 = new bhy(function1, v48Var, true ? 1 : 0);
                    r12.R0(objO6);
                } else {
                    z = true;
                }
                coj.e(v48Var, oy2.L(o7lVarH1, z, 100, (Function1) objO6), r12, r1);
            }
            function2 = function1;
            r12.w(r1);
            o48 o48Var = fz20Var.f;
            if (o48Var == null) {
                r12.F0(-418041462);
                r12.w(r1);
            } else {
                r12.F0(-418041461);
                o7l o7lVarH2 = ut3.H0(ut3.J0(phw.e(l7lVar3, 1.0f), 0.0f, 0.0f, 0.0f, y29.I, 7), y29.G, 0.0f, 2);
                ?? r6 = i2 == 32 ? 1 : r1;
                Object objO7 = r12.o0();
                Object obj7 = objO7;
                if (r6 != 0 || objO7 == pk5Var) {
                    chy chyVar5 = new chy(function2, (byte) 27);
                    r12.R0(chyVar5);
                    obj7 = chyVar5;
                }
                k48.a(o48Var, oy2.L(o7lVarH2, true, 100, (Function1) obj7), r12, r1);
                r12.w(r1);
            }
            srx srxVar = fz20Var.g;
            if (srxVar == null) {
                r12.F0(-417423074);
                r12.w(r1);
            } else {
                r12.F0(-417423073);
                o7l o7lVarH3 = ut3.H0(ut3.J0(phw.e(l7lVar3, 1.0f), 0.0f, 0.0f, 0.0f, y29.I, 7), y29.G, 0.0f, 2);
                ?? r2 = i2 == 32 ? 1 : r1;
                Object objO8 = r12.o0();
                Object obj8 = objO8;
                if (r2 != 0 || objO8 == pk5Var) {
                    chy chyVar6 = new chy(function2, (byte) 28);
                    r12.R0(chyVar6);
                    obj8 = chyVar6;
                }
                B(srxVar, oy2.L(o7lVarH3, true, 100, (Function1) obj8), r12, r1);
                r12.w(r1);
            }
        } else {
            function2 = function1;
            r12.w0();
        }
        f6s f6sVarE = r12.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(fz20Var, function2, i, (byte) 16);
        }
    }

    public static final void N(gz20 gz20Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        gz20Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1578914001);
        int i2 = (wceVar.h(gz20Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = gz20Var instanceof fz20;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(1212907192);
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                M((fz20) gz20Var, function1, wceVar, i2 & 126);
                wceVar.w(true);
                wceVar.w(false);
            } else if (gz20Var instanceof cz20) {
                wceVar.F0(1212912896);
                r2j.w(wceVar, 6);
                wceVar.w(false);
            } else {
                if (!(gz20Var instanceof bz20) && !(gz20Var instanceof dz20)) {
                    throw yjx.p(wceVar, 1212905115, false);
                }
                wceVar.F0(1212917013);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zy20(gz20Var, function1, o7lVar2, i, (byte) 0);
        }
    }

    public static final void O(gz20 gz20Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        gz20Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(149254021);
        int i2 = i | (wceVar.h(gz20Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Unit unit = Unit.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new chy(function1, (byte) 22);
                wceVar.R0(objO0);
            }
            isg.f(unit, (Function1) objO0, wceVar);
            boolean z2 = gz20Var instanceof fz20;
            l7l l7lVar = l7l.b;
            if (z2) {
                wceVar.F0(1699206359);
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                fz20 fz20Var = (fz20) gz20Var;
                ip5 ip5Var = fz20Var.c;
                boolean z3 = i3 == 32;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new chy(function1, (byte) 29);
                    wceVar.R0(objO1);
                }
                Function1 function2 = (Function1) objO1;
                o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 156.0f);
                float f = y29.G;
                o7l o7lVarH0 = ut3.H0(o7lVarG, f, 0.0f, 2);
                boolean z4 = i3 == 32;
                Object objO2 = wceVar.o0();
                if (z4 || objO2 == pk5Var) {
                    objO2 = new az20(function1, b);
                    wceVar.R0(objO2);
                }
                psg.d(ip5Var, function2, oy2.L(o7lVarH0, true, 100, (Function1) objO2), wceVar, 0);
                ez20 ez20Var = fz20Var.k;
                if (ez20Var == null) {
                    wceVar.F0(-174299660);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-174299659);
                    f6j.n(ez20Var, ut3.J0(ut3.H0(l7lVar, f, 0.0f, 2), 0.0f, y29.E, 0.0f, y29.D, 5), wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(false);
            } else if (gz20Var instanceof cz20) {
                wceVar.F0(1699244146);
                r2j.x(wceVar, 6);
                wceVar.w(false);
            } else {
                if (!(gz20Var instanceof bz20) && !(gz20Var instanceof dz20)) {
                    throw yjx.p(wceVar, 1699204280, false);
                }
                wceVar.F0(1699248201);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zy20(gz20Var, function1, o7lVar2, i, (byte) 1);
        }
    }

    public static final void P(gz20 gz20Var, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        o7l o7lVarL;
        l7l l7lVar;
        boolean z;
        gz20Var.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1297095776);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(gz20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = (i4 == 32) | ((i3 & 896) == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new p07(function1, function0, (byte) 14);
                wceVar.R0(objO0);
            }
            Function0 function2 = (Function0) objO0;
            boolean z3 = gz20Var instanceof fz20;
            l7l l7lVar2 = l7l.b;
            if (z3) {
                o7lVarL = oy2.L(l7lVar2, true, 100, new g5m(function1, (byte) 26));
            } else if (gz20Var instanceof bz20) {
                o7lVarL = oy2.L(l7lVar2, true, 100, new g5m(function1, (byte) 27));
            } else {
                if (!(gz20Var instanceof dz20) && !(gz20Var instanceof cz20)) {
                    k530.a();
                    return;
                }
                o7lVarL = l7lVar2;
            }
            if (z3) {
                wceVar.F0(-39982307);
                o7l o7lVarE = phw.e(o7lVarL, 1.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                fz20 fz20Var = (fz20) gz20Var;
                pp5 pp5Var = fz20Var.b;
                o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
                float f = y29.G;
                keh.d(pp5Var, function2, function1, ut3.H0(ut3.J0(o7lVarE2, 0.0f, 0.0f, 0.0f, f, 7), f, 0.0f, 2), wceVar, (i3 << 3) & 896);
                wceVar.w(true);
                uws uwsVar = fz20Var.i;
                if (uwsVar == null) {
                    wceVar.F0(-39438692);
                    wceVar.w(false);
                    z = false;
                } else {
                    wceVar.F0(-39438691);
                    boolean zH = (i4 == 32) | wceVar.h(uwsVar);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new jws(function1, uwsVar, (byte) 5);
                        wceVar.R0(objO1);
                    }
                    Function0 function3 = (Function0) objO1;
                    boolean zH2 = (i4 == 32) | wceVar.h(uwsVar);
                    Object objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new jws(function1, uwsVar, (byte) 6);
                        wceVar.R0(objO2);
                    }
                    Function0 function4 = (Function0) objO2;
                    boolean z4 = i4 == 32;
                    Object objO3 = wceVar.o0();
                    if (z4 || objO3 == pk5Var) {
                        objO3 = new do10(function1, (byte) 7);
                        wceVar.R0(objO3);
                    }
                    thj.n(uwsVar, function3, function4, (Function0) objO3, wceVar, 0);
                    z = false;
                    wceVar.w(false);
                    Unit unit = Unit.a;
                }
                wceVar.w(z);
            } else {
                boolean z5 = true;
                if (gz20Var instanceof cz20) {
                    wceVar.F0(968575064);
                    r2j.y(0, wceVar, o7lVarL, function2);
                    wceVar.w(false);
                } else if (gz20Var instanceof bz20) {
                    wceVar.F0(968580424);
                    if (i4 != 32) {
                        z5 = false;
                    }
                    Object objO4 = wceVar.o0();
                    if (z5 || objO4 == pk5Var) {
                        objO4 = new do10(function1, (byte) 8);
                        wceVar.R0(objO4);
                    }
                    l7lVar = l7lVar2;
                    s9j.d((Function0) objO4, function2, true, o7lVarL, wceVar, 384, 0);
                    wceVar.w(false);
                } else {
                    l7lVar = l7lVar2;
                    if (!(gz20Var instanceof dz20)) {
                        throw yjx.p(wceVar, 968539805, false);
                    }
                    wceVar.F0(968588996);
                    wceVar.w(false);
                }
                o7lVar2 = l7lVar;
            }
            l7lVar = l7lVar2;
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) gz20Var, (Object) function1, (Object) function0, (Object) o7lVar2, i, (byte) 25);
        }
    }

    public static final void Q(RecyclerView recyclerView, float f) {
        recyclerView.getClass();
        y.a("VerticalMarginDebug", "setting end margin: " + f);
        wb3 wb3VarD0 = d0(recyclerView);
        y.a("VerticalMarginDebug", "decorator is " + wb3VarD0);
        wb3 wb3VarE = wb3.e(wb3VarD0, null, Integer.valueOf((int) f), 5);
        y.a("VerticalMarginDebug", "decorator is now " + wb3VarE);
        recyclerView.i(wb3VarE);
        recyclerView.S();
    }

    public static final void R(RecyclerView recyclerView, float f) {
        recyclerView.getClass();
        y.a("VerticalMarginDebug", "setting start margin: " + f);
        wb3 wb3VarD0 = d0(recyclerView);
        y.a("VerticalMarginDebug", "decorator is " + wb3VarD0);
        wb3 wb3VarE = wb3.e(wb3VarD0, Integer.valueOf((int) f), null, 6);
        y.a("VerticalMarginDebug", "decorator is now " + wb3VarE);
        recyclerView.i(wb3VarE);
        recyclerView.S();
    }

    public static SafeParcelable S(byte[] bArr, Parcelable.Creator creator) {
        cn1.x(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        SafeParcelable safeParcelable = (SafeParcelable) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return safeParcelable;
    }

    public static SafeParcelable T(Intent intent, String str, Parcelable.Creator creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        return S(byteArrayExtra, creator);
    }

    public static final boolean U(int i) {
        return i == 0;
    }

    public static final List V(zfr zfrVar, c720 c720Var) {
        if (zfrVar instanceof wfr) {
            return c720Var.a;
        }
        if (zfrVar instanceof yfr) {
            return c720Var.a(((yfr) zfrVar).a);
        }
        if (zfrVar instanceof xfr) {
            xfr xfrVar = (xfr) zfrVar;
            return c720Var.b(xfrVar.a, xfrVar.b);
        }
        k530.a();
        return null;
    }

    public static PendingIntent W(int i, Context context, Intent intent) {
        return PendingIntent.getActivity(context, i, intent, 201326592);
    }

    public static final boolean X(x9l x9lVar) {
        x9lVar.getClass();
        return x9lVar.k() == i6l.FINAL && x9lVar.L() != ln4.ENUM_CLASS;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:23:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:3:0x0002->B:28:?, LOOP_END, SYNTHETIC] */
    public static eow Y(View view) {
        ViewGroup viewGroup;
        Object parent;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (view instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) view;
                break;
            }
            if (!(view instanceof FrameLayout)) {
                parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                if (view == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            } else {
                if (((FrameLayout) view).getId() == 16908290) {
                    viewGroup = (ViewGroup) view;
                    break;
                }
                viewGroup2 = (ViewGroup) view;
                parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                if (view == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            }
        }
        if (viewGroup == null) {
            k530.l("could not find snackbar parent");
            return null;
        }
        View viewInflate = q6c.n(viewGroup).inflate(R.layout.snackbar_with_title, viewGroup, false);
        viewInflate.getClass();
        eow eowVar = new eow(viewGroup, viewInflate, new swf((Object) viewInflate, (byte) 22));
        eowVar.e = Level.TRACE_INT;
        eowVar.c.setBackgroundColor(0);
        return eowVar;
    }

    public static final sp10 Z(sp10 sp10Var, Function1 function1) {
        if (sp10Var instanceof qp10) {
            qp10 qp10Var = (qp10) sp10Var;
            return qp10.c(qp10Var, null, null, (np10) function1.invoke(qp10Var.d), 3);
        }
        if (sp10Var instanceof rp10) {
            rp10 rp10Var = (rp10) sp10Var;
            return rp10.c(rp10Var, null, null, (np10) function1.invoke(rp10Var.d), 3);
        }
        k530.a();
        return null;
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final sp10 a0(sp10 sp10Var, Function1 function1) {
        sp10Var.getClass();
        if (sp10Var instanceof qp10) {
            qp10 qp10Var = (qp10) sp10Var;
            return qp10.c(qp10Var, isg.c0((Collection) function1.invoke(CollectionsKt.O0(qp10Var.b))), null, null, 6);
        }
        if (sp10Var instanceof rp10) {
            rp10 rp10Var = (rp10) sp10Var;
            return rp10.c(rp10Var, isg.c0((Collection) function1.invoke(new ArrayList(rp10Var.b))), null, null, 6);
        }
        k530.a();
        return null;
    }

    public static final void b(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(493566119);
        if (wceVar.t0(i & 1, i != 0)) {
            Float fValueOf = Float.valueOf(0.5f);
            long j = vz4.b;
            rj3.a(ga20.m(yg8.m(phw.d(l7l.b, 1.0f), ofj.N(new Pair[]{new Pair(fValueOf, new vz4(vz4.c(j, 0.0f))), new Pair(Float.valueOf(1.0f), new vz4(vz4.c(j, 0.8f)))}, 0.0f, 0.0f, 14), null, 0.0f, 6), 1.0f), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 17);
        }
    }

    public static final sp10 b0(sp10 sp10Var, Function1 function1) {
        sp10Var.getClass();
        if (sp10Var instanceof qp10) {
            qp10 qp10Var = (qp10) sp10Var;
            return qp10.c(qp10Var, null, (cm10) function1.invoke(qp10Var.c), null, 5);
        }
        if (sp10Var instanceof rp10) {
            return sp10Var;
        }
        k530.a();
        return null;
    }

    public static final void c(List list, rk5 rk5Var, int i) {
        Feature featureFromGeometry;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-731823905);
        int i2 = (wceVar.h(list) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str = (String) objO0;
            boolean zH = wceVar.h(null);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new xje(str);
                wceVar.R0(objO1);
            }
            xje xjeVar = (xje) objO1;
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            int i3 = 0;
            for (Object obj : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                Point point = ((dam) obj).a;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("index_label", Integer.valueOf(i3));
                arrayList.add(Feature.fromGeometry(point, jsonObject));
                i3 = i4;
            }
            xjeVar.j(new lje(new hfj(arrayList)));
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str2 = (String) objO2;
            boolean zH2 = wceVar.h(null);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new xje(str2);
                wceVar.R0(objO3);
            }
            xje xjeVar2 = (xje) objO3;
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            for (Object obj2 : list2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    iz4.p();
                    throw null;
                }
                Point point2 = ((dam) obj2).b;
                if (point2 != null) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("index_label", Integer.valueOf(i5));
                    featureFromGeometry = Feature.fromGeometry(point2, jsonObject2);
                } else {
                    featureFromGeometry = null;
                }
                if (featureFromGeometry != null) {
                    arrayList2.add(featureFromGeometry);
                }
                i5 = i6;
            }
            xjeVar2.j(new lje(new hfj(arrayList2)));
            wceVar.G0(305520276);
            wceVar.G0(-492369756);
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new mm4();
                wceVar.R0(objO4);
            }
            wceVar.w(false);
            mm4 mm4Var = (mm4) objO4;
            ((nqw) mm4Var.f).setValue(new s05(uq50.c(4294919236L)));
            ((nqw) mm4Var.o).setValue(new rl9(10.0d));
            ((nqw) mm4Var.k).setValue(new rl9(0.75d));
            Unit unit = Unit.a;
            nie.e(xjeVar, "debug-cue-exact", mm4Var, wceVar, 56);
            wceVar.w(false);
            g(xjeVar, wceVar, 0);
            wceVar.G0(305520276);
            wceVar.G0(-492369756);
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = new mm4();
                wceVar.R0(objO5);
            }
            wceVar.w(false);
            mm4 mm4Var2 = (mm4) objO5;
            ((nqw) mm4Var2.f).setValue(new s05(uq50.c(4282664191L)));
            ((nqw) mm4Var2.o).setValue(new rl9(8.0d));
            ((nqw) mm4Var2.k).setValue(new rl9(0.75d));
            nie.e(xjeVar2, "debug-cue-projected", mm4Var2, wceVar, 56);
            wceVar.w(false);
            g(xjeVar2, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d01(list, i, (byte) 4);
        }
    }

    public static OkHttpGlideModule c0(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                if (objNewInstance instanceof OkHttpGlideModule) {
                    return (OkHttpGlideModule) objNewInstance;
                }
                k530.m(rr4.j(objNewInstance, "Expected instanceof GlideModule, but found: "));
                return null;
            } catch (IllegalAccessException e) {
                f0(cls, e);
                throw null;
            } catch (InstantiationException e2) {
                f0(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                f0(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                f0(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            bwm.q("Unable to find GlideModule implementation", e5);
            return null;
        }
    }

    public static final void d(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(102049470);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVarG = phw.g(phw.e(o7lVar, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51((byte) 8, i, i2, o7lVar);
        }
    }

    public static final wb3 d0(RecyclerView recyclerView) {
        recyclerView.getClass();
        y.a("VerticalMarginDebug", "decorator count " + recyclerView.getItemDecorationCount());
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            sjs sjsVarQ = recyclerView.Q(i);
            sjsVarQ.getClass();
            if (sjsVarQ instanceof wb3) {
                recyclerView.g0(sjsVarQ);
                y.a("VerticalMarginDebug", "found existing decorator");
                return (wb3) sjsVarQ;
            }
        }
        y.a("VerticalMarginDebug", "creating new decorator");
        return new wb3(null, null);
    }

    public static final void e(final eam eamVar, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        LineString lineStringQ;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1658451050);
        int i2 = (wceVar.h(eamVar) ? 4 : 2) | i;
        final byte b = 1;
        final byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if (eamVar == null || (lineStringQ = s7j.Q(iz4.j(eamVar.a, eamVar.b))) == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(eamVar, i, b2) { // from class: c9m
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ eam c;

                        {
                            this.b = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    s2j.e(this.c, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    s2j.e(this.c, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                String str = (String) objO0;
                boolean zH = wceVar.h(null);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new xje(str);
                    wceVar.R0(objO1);
                }
                xje xjeVar = (xje) objO1;
                xjeVar.j(new lje(gfj.m0(a.c(Feature.fromGeometry(lineStringQ)))));
                wceVar.G0(986585308);
                wceVar.G0(-492369756);
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = jg3.f(d6e.t("COMPOSE_LAYER_ID_line", '_'), wceVar);
                }
                wceVar.w(false);
                String str2 = (String) objO2;
                wceVar.G0(-492369756);
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new ybi();
                    wceVar.R0(objO3);
                }
                wceVar.w(false);
                ybi ybiVar = (ybi) objO3;
                ((nqw) ybiVar.L).setValue(new rl9(0.8d));
                ((nqw) ybiVar.X).setValue(new rl9(5.0d));
                ((nqw) ybiVar.r).setValue(new s05(uq50.c(4293767974L)));
                Unit unit = Unit.a;
                yqk.l(xjeVar, str2, ybiVar, wceVar, 8);
                wceVar.w(false);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(eamVar, i, b) { // from class: c9m
                public final /* synthetic */ byte b;
                public final /* synthetic */ eam c;

                {
                    this.b = b;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            s2j.e(this.c, rk5Var2, p45.i0(1));
                            break;
                        default:
                            s2j.e(this.c, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void e0(ViewPager2 viewPager2, w5z w5zVar, int i) {
        View view;
        View viewFindViewWithTag;
        Context context = viewPager2.getContext();
        if (context == null || (view = (View) w5zVar.c.get(Integer.valueOf(i))) == null || (viewFindViewWithTag = view.findViewWithTag(context.getString(R.string.resizeableContentTag))) == null) {
            return;
        }
        viewFindViewWithTag.post(new w0v(viewFindViewWithTag, viewPager2, (byte) 12));
    }

    public static final void f(a3v a3vVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1108644543);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(a3vVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(48.0f) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarC = phw.c(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            cpy cpyVar = a3vVar.a;
            tfg tfgVar = a3vVar.b;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            wceVar.w(true);
            if (tfgVar.b.isEmpty()) {
                wceVar.F0(628652863);
                wceVar.w(false);
            } else {
                wceVar.F0(628500064);
                rzi.q(tfgVar, wceVar, i3 & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(a3vVar, i, (byte) 26);
        }
    }

    public static void f0(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(fbu.i(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }

    public static final void g(xje xjeVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1840763223);
        int i2 = (wceVar.h(xjeVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objD = d6e.d(830656548, -492369756, wceVar);
            pk5 pk5Var = qk5.a;
            if (objD == pk5Var) {
                objD = jg3.f(d6e.t("COMPOSE_LAYER_ID_symbol", '_'), wceVar);
            }
            wceVar.w(false);
            String str = (String) objD;
            wceVar.G0(-492369756);
            Object objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = new cyx();
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            cyx cyxVar = (cyx) objO0;
            b5c[] b5cVarArr = {new b5c("index_label")};
            y4c y4cVar = new y4c("get");
            y4cVar.a(b5cVarArr[0]);
            ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar.c()));
            ((nqw) cyxVar.x0).setValue(new s05(vz4.e));
            ((nqw) cyxVar.P).setValue(new rl9(10.0d));
            ((nqw) cyxVar.x).setValue(new lg3(true));
            ((nqw) cyxVar.B).setValue(new lg3(true));
            Unit unit = Unit.a;
            e9j.z(xjeVar, str, cyxVar, wceVar, 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(xjeVar, i, (byte) 5);
        }
    }

    public static final ExtractedText g0(vly vlyVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = vlyVar.a.c;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = vlyVar.b;
        extractedText.selectionStart = tny.f(j);
        extractedText.selectionEnd = tny.e(j);
        extractedText.flags = !StringsKt.M(vlyVar.a.c, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final void h(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1652731277);
        if (wceVar.t0(i & 1, i != 0)) {
            ka3 ka3Var = jy9.g;
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            Unit unit = Unit.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = es6.i;
                wceVar.R0(objO0);
            }
            o7l o7lVarA = owx.a(o7lVarD, unit, (PointerInputEventHandler) objO0);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarA, vz4.c(py8.d.d(wceVar), 0.92f), bb20.k);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hct.k.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 24);
        }
    }

    public static final LocalDate h0(zfr zfrVar) {
        Object fctVar;
        Integer numA = zfrVar.a();
        if (numA == null) {
            return null;
        }
        int iIntValue = numA.intValue();
        try {
            ect ectVar = gct.c;
            Integer numB = zfrVar.b();
            fctVar = LocalDate.of(iIntValue, numB != null ? numB.intValue() : 1, 1);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return (LocalDate) (fctVar instanceof fct ? null : fctVar);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0371  */
    /* JADX WARN: Code duplicated, block: B:106:0x037d  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x022a  */
    /* JADX WARN: Code duplicated, block: B:59:0x022e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0258  */
    /* JADX WARN: Code duplicated, block: B:65:0x0262  */
    /* JADX WARN: Code duplicated, block: B:71:0x028a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0291  */
    /* JADX WARN: Code duplicated, block: B:76:0x02b6 A[PHI: r14
  0x02b6: PHI (r14v9 float) = (r14v3 float), (r14v7 float) binds: [B:75:0x02b4, B:79:0x02c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:79:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:82:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:90:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:95:0x031c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0326  */
    public static final void i(t05 t05Var, q510 q510Var, vxv vxvVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        t05 t05Var2;
        q510 q510Var2;
        vxv vxvVar2;
        int i3;
        boolean z;
        vxv vxvVar3;
        q510 q510Var3;
        t05 t05Var3;
        f6s f6sVarE;
        q510 q510Var4;
        Object objO0;
        pk5 pk5Var;
        t05 t05Var4;
        long jD;
        long jA;
        long jA2;
        long j;
        long jC;
        boolean zG;
        Object objO1;
        float fB;
        float fB2;
        float f;
        float f2;
        float f3;
        float f4;
        int i4;
        float fB3;
        int i5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(53836214);
        if ((i2 & 1) == 0) {
            t05Var2 = t05Var;
            int i6 = wceVar.h(t05Var2) ? 4 : 2;
            int i7 = i6 | i;
            if ((i2 & 2) == 0) {
                q510Var2 = q510Var;
                int i8 = wceVar.h(q510Var2) ? 32 : 16;
                int i9 = i7 | i8;
                if ((i2 & 4) == 0) {
                    vxvVar2 = vxvVar;
                    int i10 = wceVar.h(vxvVar2) ? 256 : 128;
                    i3 = i9 | i10;
                    if ((i & 3072) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i5 = 2048;
                        } else {
                            i5 = 1024;
                        }
                        i3 |= i5;
                    }
                    if ((i3 & 1171) != 1170) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i3 & 1, z)) {
                        wceVar.y0();
                        if ((i & 1) != 0 || wceVar.R()) {
                            if ((i2 & 1) != 0) {
                                t05Var2 = (t05) wceVar.n(u05.a);
                            }
                            if ((i2 & 2) != 0) {
                                q510Var4 = (q510) wceVar.n(r510.b);
                            } else {
                                q510Var4 = q510Var2;
                            }
                            if ((i2 & 4) != 0) {
                                vxvVar2 = (vxv) wceVar.n(wxv.a);
                            }
                        } else {
                            wceVar.w0();
                            q510Var4 = q510Var2;
                        }
                        wceVar.x();
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            t05 t05Var5 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                            wceVar.R0(t05Var5);
                            objO0 = t05Var5;
                        }
                        t05Var4 = (t05) objO0;
                        bx9 bx9Var = u05.a;
                        ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
                        vz4 vz4Var = (vz4) ((nqw) t05Var2.b).getValue();
                        long j2 = vz4Var.a;
                        ((nqw) t05Var4.b).setValue(vz4Var);
                        ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
                        vz4 vz4Var2 = (vz4) ((nqw) t05Var2.d).getValue();
                        long j3 = vz4Var2.a;
                        ((nqw) t05Var4.d).setValue(vz4Var2);
                        ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
                        ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
                        ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
                        vz4 vz4Var3 = (vz4) ((nqw) t05Var2.h).getValue();
                        long j4 = vz4Var3.a;
                        ((nqw) t05Var4.h).setValue(vz4Var3);
                        vz4 vz4Var4 = (vz4) ((nqw) t05Var2.i).getValue();
                        long j5 = vz4Var4.a;
                        ((nqw) t05Var4.i).setValue(vz4Var4);
                        vz4 vz4Var5 = (vz4) ((nqw) t05Var2.j).getValue();
                        long j6 = vz4Var5.a;
                        ((nqw) t05Var4.j).setValue(vz4Var5);
                        ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
                        vz4 vz4Var6 = (vz4) ((nqw) t05Var2.l).getValue();
                        long j7 = vz4Var6.a;
                        ((nqw) t05Var4.l).setValue(vz4Var6);
                        ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
                        lut lutVarA = kut.a(7, 0L, false);
                        jD = t05Var4.d();
                        jA = t05Var4.a();
                        wceVar.F0(-2060762245);
                        jA2 = u05.a(t05Var4, jA);
                        if (jA2 != 16) {
                            j = jA2;
                        } else {
                            j = ((vz4) wceVar.n(wa6.a)).a;
                        }
                        wceVar.w(false);
                        t05 t05Var6 = t05Var2;
                        long j8 = ((vz4) wceVar.n(wa6.a)).a;
                        jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j8)) >= 0.5d : ((double) uq50.R(j8)) <= 0.5d) ? 0.6f : 0.74f);
                        zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
                        objO1 = wceVar.o0();
                        if (!zG || objO1 == pk5Var) {
                            long jD2 = t05Var4.d();
                            fB = r2j.B(jD, 0.4f, jC, jA);
                            fB2 = r2j.B(jD, 0.2f, jC, jA);
                            f = 0.4f;
                            if (fB >= 4.5f) {
                                f4 = 1.0f;
                            } else if (fB2 >= 4.5f) {
                                f2 = 0.2f;
                                f3 = 0.4f;
                                f4 = 1.0f;
                                for (i4 = 0; i4 < 7; i4++) {
                                    fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                                    if (0.0f > fB3 && fB3 <= 0.01f) {
                                        break;
                                    }
                                    if (fB3 < 0.0f) {
                                        f3 = f;
                                    } else {
                                        f2 = f;
                                    }
                                    f = (f3 + f2) / 2.0f;
                                }
                            } else {
                                f = 0.2f;
                                f4 = 1.0f;
                            }
                            objO1 = new boy(jD2, vz4.c(jD, f));
                            wceVar.R0(objO1);
                        } else {
                            f4 = 1.0f;
                        }
                        boy boyVar = (boy) objO1;
                        bx9 bx9Var2 = u05.a;
                        cor corVarA = bx9Var2.a(t05Var4);
                        bx9 bx9Var3 = ka6.a;
                        long j9 = ((vz4) wceVar.n(wa6.a)).a;
                        isg.c(new cor[]{corVarA, bx9Var3.a(Float.valueOf((((t05) wceVar.n(bx9Var2)).g() ? ((double) uq50.R(j9)) >= 0.5d : ((double) uq50.R(j9)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA), wxv.a.a(vxvVar2), coy.a.a(boyVar), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
                        t05Var3 = t05Var6;
                        vxvVar3 = vxvVar2;
                        q510Var3 = q510Var4;
                    } else {
                        wceVar.w0();
                        vxvVar3 = vxvVar2;
                        q510Var3 = q510Var2;
                        t05Var3 = t05Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
                    }
                }
                vxvVar2 = vxvVar;
                i3 = i9 | i10;
                if ((i & 3072) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0) {
                        if ((i2 & 1) != 0) {
                            t05Var2 = (t05) wceVar.n(u05.a);
                        }
                        if ((i2 & 2) != 0) {
                            q510Var4 = (q510) wceVar.n(r510.b);
                        } else {
                            q510Var4 = q510Var2;
                        }
                        if ((i2 & 4) != 0) {
                            vxvVar2 = (vxv) wceVar.n(wxv.a);
                        }
                    } else {
                        if ((i2 & 1) != 0) {
                            t05Var2 = (t05) wceVar.n(u05.a);
                        }
                        if ((i2 & 2) != 0) {
                            q510Var4 = (q510) wceVar.n(r510.b);
                        } else {
                            q510Var4 = q510Var2;
                        }
                        if ((i2 & 4) != 0) {
                            vxvVar2 = (vxv) wceVar.n(wxv.a);
                        }
                    }
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        t05 t05Var7 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                        wceVar.R0(t05Var7);
                        objO0 = t05Var7;
                    }
                    t05Var4 = (t05) objO0;
                    bx9 bx9Var4 = u05.a;
                    ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
                    vz4 vz4Var7 = (vz4) ((nqw) t05Var2.b).getValue();
                    long j10 = vz4Var7.a;
                    ((nqw) t05Var4.b).setValue(vz4Var7);
                    ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
                    vz4 vz4Var8 = (vz4) ((nqw) t05Var2.d).getValue();
                    long j11 = vz4Var8.a;
                    ((nqw) t05Var4.d).setValue(vz4Var8);
                    ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
                    ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
                    ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
                    vz4 vz4Var9 = (vz4) ((nqw) t05Var2.h).getValue();
                    long j12 = vz4Var9.a;
                    ((nqw) t05Var4.h).setValue(vz4Var9);
                    vz4 vz4Var10 = (vz4) ((nqw) t05Var2.i).getValue();
                    long j13 = vz4Var10.a;
                    ((nqw) t05Var4.i).setValue(vz4Var10);
                    vz4 vz4Var11 = (vz4) ((nqw) t05Var2.j).getValue();
                    long j14 = vz4Var11.a;
                    ((nqw) t05Var4.j).setValue(vz4Var11);
                    ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
                    vz4 vz4Var12 = (vz4) ((nqw) t05Var2.l).getValue();
                    long j15 = vz4Var12.a;
                    ((nqw) t05Var4.l).setValue(vz4Var12);
                    ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
                    lut lutVarA2 = kut.a(7, 0L, false);
                    jD = t05Var4.d();
                    jA = t05Var4.a();
                    wceVar.F0(-2060762245);
                    jA2 = u05.a(t05Var4, jA);
                    if (jA2 != 16) {
                        j = jA2;
                    } else {
                        j = ((vz4) wceVar.n(wa6.a)).a;
                    }
                    wceVar.w(false);
                    t05 t05Var8 = t05Var2;
                    long j16 = ((vz4) wceVar.n(wa6.a)).a;
                    jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j16)) >= 0.5d : ((double) uq50.R(j16)) <= 0.5d) ? 0.6f : 0.74f);
                    zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
                    objO1 = wceVar.o0();
                    if (zG) {
                        long jD3 = t05Var4.d();
                        fB = r2j.B(jD, 0.4f, jC, jA);
                        fB2 = r2j.B(jD, 0.2f, jC, jA);
                        f = 0.4f;
                        if (fB >= 4.5f) {
                            f4 = 1.0f;
                        } else if (fB2 >= 4.5f) {
                            f = 0.2f;
                            f4 = 1.0f;
                        } else {
                            f2 = 0.2f;
                            f3 = 0.4f;
                            f4 = 1.0f;
                            while (i4 < 7) {
                                fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                                if (0.0f > fB3) {
                                }
                                if (fB3 < 0.0f) {
                                    f3 = f;
                                } else {
                                    f2 = f;
                                }
                                f = (f3 + f2) / 2.0f;
                            }
                        }
                        objO1 = new boy(jD3, vz4.c(jD, f));
                        wceVar.R0(objO1);
                    } else {
                        long jD4 = t05Var4.d();
                        fB = r2j.B(jD, 0.4f, jC, jA);
                        fB2 = r2j.B(jD, 0.2f, jC, jA);
                        f = 0.4f;
                        if (fB >= 4.5f) {
                            f4 = 1.0f;
                        } else if (fB2 >= 4.5f) {
                            f = 0.2f;
                            f4 = 1.0f;
                        } else {
                            f2 = 0.2f;
                            f3 = 0.4f;
                            f4 = 1.0f;
                            while (i4 < 7) {
                                fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                                if (0.0f > fB3) {
                                }
                                if (fB3 < 0.0f) {
                                    f3 = f;
                                } else {
                                    f2 = f;
                                }
                                f = (f3 + f2) / 2.0f;
                            }
                        }
                        objO1 = new boy(jD4, vz4.c(jD, f));
                        wceVar.R0(objO1);
                    }
                    boy boyVar2 = (boy) objO1;
                    bx9 bx9Var5 = u05.a;
                    cor corVarA2 = bx9Var5.a(t05Var4);
                    bx9 bx9Var6 = ka6.a;
                    long j17 = ((vz4) wceVar.n(wa6.a)).a;
                    isg.c(new cor[]{corVarA2, bx9Var6.a(Float.valueOf((((t05) wceVar.n(bx9Var5)).g() ? ((double) uq50.R(j17)) >= 0.5d : ((double) uq50.R(j17)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA2), wxv.a.a(vxvVar2), coy.a.a(boyVar2), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
                    t05Var3 = t05Var8;
                    vxvVar3 = vxvVar2;
                    q510Var3 = q510Var4;
                } else {
                    wceVar.w0();
                    vxvVar3 = vxvVar2;
                    q510Var3 = q510Var2;
                    t05Var3 = t05Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
                }
            }
            q510Var2 = q510Var;
            int i11 = i7 | i8;
            if ((i2 & 4) == 0) {
                vxvVar2 = vxvVar;
                if (wceVar.h(vxvVar2)) {
                }
                i3 = i11 | i10;
                if ((i & 3072) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0) {
                        if ((i2 & 1) != 0) {
                            t05Var2 = (t05) wceVar.n(u05.a);
                        }
                        if ((i2 & 2) != 0) {
                            q510Var4 = (q510) wceVar.n(r510.b);
                        } else {
                            q510Var4 = q510Var2;
                        }
                        if ((i2 & 4) != 0) {
                            vxvVar2 = (vxv) wceVar.n(wxv.a);
                        }
                    } else {
                        if ((i2 & 1) != 0) {
                            t05Var2 = (t05) wceVar.n(u05.a);
                        }
                        if ((i2 & 2) != 0) {
                            q510Var4 = (q510) wceVar.n(r510.b);
                        } else {
                            q510Var4 = q510Var2;
                        }
                        if ((i2 & 4) != 0) {
                            vxvVar2 = (vxv) wceVar.n(wxv.a);
                        }
                    }
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        t05 t05Var9 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                        wceVar.R0(t05Var9);
                        objO0 = t05Var9;
                    }
                    t05Var4 = (t05) objO0;
                    bx9 bx9Var7 = u05.a;
                    ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
                    vz4 vz4Var13 = (vz4) ((nqw) t05Var2.b).getValue();
                    long j18 = vz4Var13.a;
                    ((nqw) t05Var4.b).setValue(vz4Var13);
                    ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
                    vz4 vz4Var14 = (vz4) ((nqw) t05Var2.d).getValue();
                    long j19 = vz4Var14.a;
                    ((nqw) t05Var4.d).setValue(vz4Var14);
                    ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
                    ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
                    ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
                    vz4 vz4Var15 = (vz4) ((nqw) t05Var2.h).getValue();
                    long j110 = vz4Var15.a;
                    ((nqw) t05Var4.h).setValue(vz4Var15);
                    vz4 vz4Var16 = (vz4) ((nqw) t05Var2.i).getValue();
                    long j111 = vz4Var16.a;
                    ((nqw) t05Var4.i).setValue(vz4Var16);
                    vz4 vz4Var17 = (vz4) ((nqw) t05Var2.j).getValue();
                    long j112 = vz4Var17.a;
                    ((nqw) t05Var4.j).setValue(vz4Var17);
                    ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
                    vz4 vz4Var18 = (vz4) ((nqw) t05Var2.l).getValue();
                    long j113 = vz4Var18.a;
                    ((nqw) t05Var4.l).setValue(vz4Var18);
                    ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
                    lut lutVarA3 = kut.a(7, 0L, false);
                    jD = t05Var4.d();
                    jA = t05Var4.a();
                    wceVar.F0(-2060762245);
                    jA2 = u05.a(t05Var4, jA);
                    if (jA2 != 16) {
                        j = jA2;
                    } else {
                        j = ((vz4) wceVar.n(wa6.a)).a;
                    }
                    wceVar.w(false);
                    t05 t05Var10 = t05Var2;
                    long j114 = ((vz4) wceVar.n(wa6.a)).a;
                    jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j114)) >= 0.5d : ((double) uq50.R(j114)) <= 0.5d) ? 0.6f : 0.74f);
                    zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
                    objO1 = wceVar.o0();
                    if (zG) {
                        long jD5 = t05Var4.d();
                        fB = r2j.B(jD, 0.4f, jC, jA);
                        fB2 = r2j.B(jD, 0.2f, jC, jA);
                        f = 0.4f;
                        if (fB >= 4.5f) {
                            f4 = 1.0f;
                        } else if (fB2 >= 4.5f) {
                            f = 0.2f;
                            f4 = 1.0f;
                        } else {
                            f2 = 0.2f;
                            f3 = 0.4f;
                            f4 = 1.0f;
                            while (i4 < 7) {
                                fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                                if (0.0f > fB3) {
                                }
                                if (fB3 < 0.0f) {
                                    f3 = f;
                                } else {
                                    f2 = f;
                                }
                                f = (f3 + f2) / 2.0f;
                            }
                        }
                        objO1 = new boy(jD5, vz4.c(jD, f));
                        wceVar.R0(objO1);
                    } else {
                        long jD6 = t05Var4.d();
                        fB = r2j.B(jD, 0.4f, jC, jA);
                        fB2 = r2j.B(jD, 0.2f, jC, jA);
                        f = 0.4f;
                        if (fB >= 4.5f) {
                            f4 = 1.0f;
                        } else if (fB2 >= 4.5f) {
                            f = 0.2f;
                            f4 = 1.0f;
                        } else {
                            f2 = 0.2f;
                            f3 = 0.4f;
                            f4 = 1.0f;
                            while (i4 < 7) {
                                fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                                if (0.0f > fB3) {
                                }
                                if (fB3 < 0.0f) {
                                    f3 = f;
                                } else {
                                    f2 = f;
                                }
                                f = (f3 + f2) / 2.0f;
                            }
                        }
                        objO1 = new boy(jD6, vz4.c(jD, f));
                        wceVar.R0(objO1);
                    }
                    boy boyVar3 = (boy) objO1;
                    bx9 bx9Var8 = u05.a;
                    cor corVarA3 = bx9Var8.a(t05Var4);
                    bx9 bx9Var9 = ka6.a;
                    long j115 = ((vz4) wceVar.n(wa6.a)).a;
                    isg.c(new cor[]{corVarA3, bx9Var9.a(Float.valueOf((((t05) wceVar.n(bx9Var8)).g() ? ((double) uq50.R(j115)) >= 0.5d : ((double) uq50.R(j115)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA3), wxv.a.a(vxvVar2), coy.a.a(boyVar3), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
                    t05Var3 = t05Var10;
                    vxvVar3 = vxvVar2;
                    q510Var3 = q510Var4;
                } else {
                    wceVar.w0();
                    vxvVar3 = vxvVar2;
                    q510Var3 = q510Var2;
                    t05Var3 = t05Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
                }
            }
            vxvVar2 = vxvVar;
            i3 = i11 | i10;
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i2 & 1) != 0) {
                        t05Var2 = (t05) wceVar.n(u05.a);
                    }
                    if ((i2 & 2) != 0) {
                        q510Var4 = (q510) wceVar.n(r510.b);
                    } else {
                        q510Var4 = q510Var2;
                    }
                    if ((i2 & 4) != 0) {
                        vxvVar2 = (vxv) wceVar.n(wxv.a);
                    }
                } else {
                    if ((i2 & 1) != 0) {
                        t05Var2 = (t05) wceVar.n(u05.a);
                    }
                    if ((i2 & 2) != 0) {
                        q510Var4 = (q510) wceVar.n(r510.b);
                    } else {
                        q510Var4 = q510Var2;
                    }
                    if ((i2 & 4) != 0) {
                        vxvVar2 = (vxv) wceVar.n(wxv.a);
                    }
                }
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    t05 t05Var11 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                    wceVar.R0(t05Var11);
                    objO0 = t05Var11;
                }
                t05Var4 = (t05) objO0;
                bx9 bx9Var10 = u05.a;
                ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
                vz4 vz4Var19 = (vz4) ((nqw) t05Var2.b).getValue();
                long j116 = vz4Var19.a;
                ((nqw) t05Var4.b).setValue(vz4Var19);
                ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
                vz4 vz4Var110 = (vz4) ((nqw) t05Var2.d).getValue();
                long j117 = vz4Var110.a;
                ((nqw) t05Var4.d).setValue(vz4Var110);
                ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
                ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
                ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
                vz4 vz4Var111 = (vz4) ((nqw) t05Var2.h).getValue();
                long j118 = vz4Var111.a;
                ((nqw) t05Var4.h).setValue(vz4Var111);
                vz4 vz4Var112 = (vz4) ((nqw) t05Var2.i).getValue();
                long j119 = vz4Var112.a;
                ((nqw) t05Var4.i).setValue(vz4Var112);
                vz4 vz4Var113 = (vz4) ((nqw) t05Var2.j).getValue();
                long j1110 = vz4Var113.a;
                ((nqw) t05Var4.j).setValue(vz4Var113);
                ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
                vz4 vz4Var114 = (vz4) ((nqw) t05Var2.l).getValue();
                long j1111 = vz4Var114.a;
                ((nqw) t05Var4.l).setValue(vz4Var114);
                ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
                lut lutVarA4 = kut.a(7, 0L, false);
                jD = t05Var4.d();
                jA = t05Var4.a();
                wceVar.F0(-2060762245);
                jA2 = u05.a(t05Var4, jA);
                if (jA2 != 16) {
                    j = jA2;
                } else {
                    j = ((vz4) wceVar.n(wa6.a)).a;
                }
                wceVar.w(false);
                t05 t05Var12 = t05Var2;
                long j1112 = ((vz4) wceVar.n(wa6.a)).a;
                jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j1112)) >= 0.5d : ((double) uq50.R(j1112)) <= 0.5d) ? 0.6f : 0.74f);
                zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
                objO1 = wceVar.o0();
                if (zG) {
                    long jD7 = t05Var4.d();
                    fB = r2j.B(jD, 0.4f, jC, jA);
                    fB2 = r2j.B(jD, 0.2f, jC, jA);
                    f = 0.4f;
                    if (fB >= 4.5f) {
                        f4 = 1.0f;
                    } else if (fB2 >= 4.5f) {
                        f = 0.2f;
                        f4 = 1.0f;
                    } else {
                        f2 = 0.2f;
                        f3 = 0.4f;
                        f4 = 1.0f;
                        while (i4 < 7) {
                            fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                            if (0.0f > fB3) {
                            }
                            if (fB3 < 0.0f) {
                                f3 = f;
                            } else {
                                f2 = f;
                            }
                            f = (f3 + f2) / 2.0f;
                        }
                    }
                    objO1 = new boy(jD7, vz4.c(jD, f));
                    wceVar.R0(objO1);
                } else {
                    long jD8 = t05Var4.d();
                    fB = r2j.B(jD, 0.4f, jC, jA);
                    fB2 = r2j.B(jD, 0.2f, jC, jA);
                    f = 0.4f;
                    if (fB >= 4.5f) {
                        f4 = 1.0f;
                    } else if (fB2 >= 4.5f) {
                        f = 0.2f;
                        f4 = 1.0f;
                    } else {
                        f2 = 0.2f;
                        f3 = 0.4f;
                        f4 = 1.0f;
                        while (i4 < 7) {
                            fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                            if (0.0f > fB3) {
                            }
                            if (fB3 < 0.0f) {
                                f3 = f;
                            } else {
                                f2 = f;
                            }
                            f = (f3 + f2) / 2.0f;
                        }
                    }
                    objO1 = new boy(jD8, vz4.c(jD, f));
                    wceVar.R0(objO1);
                }
                boy boyVar4 = (boy) objO1;
                bx9 bx9Var11 = u05.a;
                cor corVarA4 = bx9Var11.a(t05Var4);
                bx9 bx9Var12 = ka6.a;
                long j1113 = ((vz4) wceVar.n(wa6.a)).a;
                isg.c(new cor[]{corVarA4, bx9Var12.a(Float.valueOf((((t05) wceVar.n(bx9Var11)).g() ? ((double) uq50.R(j1113)) >= 0.5d : ((double) uq50.R(j1113)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA4), wxv.a.a(vxvVar2), coy.a.a(boyVar4), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
                t05Var3 = t05Var12;
                vxvVar3 = vxvVar2;
                q510Var3 = q510Var4;
            } else {
                wceVar.w0();
                vxvVar3 = vxvVar2;
                q510Var3 = q510Var2;
                t05Var3 = t05Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
            }
        }
        t05Var2 = t05Var;
        int i12 = i6 | i;
        if ((i2 & 2) == 0) {
            q510Var2 = q510Var;
            if (wceVar.h(q510Var2)) {
            }
            int i13 = i12 | i8;
            if ((i2 & 4) == 0) {
                vxvVar2 = vxvVar;
                if (wceVar.h(vxvVar2)) {
                }
                i3 = i13 | i10;
                if ((i & 3072) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0) {
                        if ((i2 & 1) != 0) {
                            t05Var2 = (t05) wceVar.n(u05.a);
                        }
                        if ((i2 & 2) != 0) {
                            q510Var4 = (q510) wceVar.n(r510.b);
                        } else {
                            q510Var4 = q510Var2;
                        }
                        if ((i2 & 4) != 0) {
                            vxvVar2 = (vxv) wceVar.n(wxv.a);
                        }
                    } else {
                        if ((i2 & 1) != 0) {
                            t05Var2 = (t05) wceVar.n(u05.a);
                        }
                        if ((i2 & 2) != 0) {
                            q510Var4 = (q510) wceVar.n(r510.b);
                        } else {
                            q510Var4 = q510Var2;
                        }
                        if ((i2 & 4) != 0) {
                            vxvVar2 = (vxv) wceVar.n(wxv.a);
                        }
                    }
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        t05 t05Var13 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                        wceVar.R0(t05Var13);
                        objO0 = t05Var13;
                    }
                    t05Var4 = (t05) objO0;
                    bx9 bx9Var13 = u05.a;
                    ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
                    vz4 vz4Var115 = (vz4) ((nqw) t05Var2.b).getValue();
                    long j1114 = vz4Var115.a;
                    ((nqw) t05Var4.b).setValue(vz4Var115);
                    ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
                    vz4 vz4Var116 = (vz4) ((nqw) t05Var2.d).getValue();
                    long j1115 = vz4Var116.a;
                    ((nqw) t05Var4.d).setValue(vz4Var116);
                    ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
                    ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
                    ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
                    vz4 vz4Var117 = (vz4) ((nqw) t05Var2.h).getValue();
                    long j1116 = vz4Var117.a;
                    ((nqw) t05Var4.h).setValue(vz4Var117);
                    vz4 vz4Var118 = (vz4) ((nqw) t05Var2.i).getValue();
                    long j1117 = vz4Var118.a;
                    ((nqw) t05Var4.i).setValue(vz4Var118);
                    vz4 vz4Var119 = (vz4) ((nqw) t05Var2.j).getValue();
                    long j1118 = vz4Var119.a;
                    ((nqw) t05Var4.j).setValue(vz4Var119);
                    ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
                    vz4 vz4Var1110 = (vz4) ((nqw) t05Var2.l).getValue();
                    long j1119 = vz4Var1110.a;
                    ((nqw) t05Var4.l).setValue(vz4Var1110);
                    ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
                    lut lutVarA5 = kut.a(7, 0L, false);
                    jD = t05Var4.d();
                    jA = t05Var4.a();
                    wceVar.F0(-2060762245);
                    jA2 = u05.a(t05Var4, jA);
                    if (jA2 != 16) {
                        j = jA2;
                    } else {
                        j = ((vz4) wceVar.n(wa6.a)).a;
                    }
                    wceVar.w(false);
                    t05 t05Var14 = t05Var2;
                    long j11110 = ((vz4) wceVar.n(wa6.a)).a;
                    jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j11110)) >= 0.5d : ((double) uq50.R(j11110)) <= 0.5d) ? 0.6f : 0.74f);
                    zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
                    objO1 = wceVar.o0();
                    if (zG) {
                        long jD9 = t05Var4.d();
                        fB = r2j.B(jD, 0.4f, jC, jA);
                        fB2 = r2j.B(jD, 0.2f, jC, jA);
                        f = 0.4f;
                        if (fB >= 4.5f) {
                            f4 = 1.0f;
                        } else if (fB2 >= 4.5f) {
                            f = 0.2f;
                            f4 = 1.0f;
                        } else {
                            f2 = 0.2f;
                            f3 = 0.4f;
                            f4 = 1.0f;
                            while (i4 < 7) {
                                fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                                if (0.0f > fB3) {
                                }
                                if (fB3 < 0.0f) {
                                    f3 = f;
                                } else {
                                    f2 = f;
                                }
                                f = (f3 + f2) / 2.0f;
                            }
                        }
                        objO1 = new boy(jD9, vz4.c(jD, f));
                        wceVar.R0(objO1);
                    } else {
                        long jD10 = t05Var4.d();
                        fB = r2j.B(jD, 0.4f, jC, jA);
                        fB2 = r2j.B(jD, 0.2f, jC, jA);
                        f = 0.4f;
                        if (fB >= 4.5f) {
                            f4 = 1.0f;
                        } else if (fB2 >= 4.5f) {
                            f = 0.2f;
                            f4 = 1.0f;
                        } else {
                            f2 = 0.2f;
                            f3 = 0.4f;
                            f4 = 1.0f;
                            while (i4 < 7) {
                                fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                                if (0.0f > fB3) {
                                }
                                if (fB3 < 0.0f) {
                                    f3 = f;
                                } else {
                                    f2 = f;
                                }
                                f = (f3 + f2) / 2.0f;
                            }
                        }
                        objO1 = new boy(jD10, vz4.c(jD, f));
                        wceVar.R0(objO1);
                    }
                    boy boyVar5 = (boy) objO1;
                    bx9 bx9Var14 = u05.a;
                    cor corVarA5 = bx9Var14.a(t05Var4);
                    bx9 bx9Var15 = ka6.a;
                    long j11111 = ((vz4) wceVar.n(wa6.a)).a;
                    isg.c(new cor[]{corVarA5, bx9Var15.a(Float.valueOf((((t05) wceVar.n(bx9Var14)).g() ? ((double) uq50.R(j11111)) >= 0.5d : ((double) uq50.R(j11111)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA5), wxv.a.a(vxvVar2), coy.a.a(boyVar5), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
                    t05Var3 = t05Var14;
                    vxvVar3 = vxvVar2;
                    q510Var3 = q510Var4;
                } else {
                    wceVar.w0();
                    vxvVar3 = vxvVar2;
                    q510Var3 = q510Var2;
                    t05Var3 = t05Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
                }
            }
            vxvVar2 = vxvVar;
            i3 = i13 | i10;
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i2 & 1) != 0) {
                        t05Var2 = (t05) wceVar.n(u05.a);
                    }
                    if ((i2 & 2) != 0) {
                        q510Var4 = (q510) wceVar.n(r510.b);
                    } else {
                        q510Var4 = q510Var2;
                    }
                    if ((i2 & 4) != 0) {
                        vxvVar2 = (vxv) wceVar.n(wxv.a);
                    }
                } else {
                    if ((i2 & 1) != 0) {
                        t05Var2 = (t05) wceVar.n(u05.a);
                    }
                    if ((i2 & 2) != 0) {
                        q510Var4 = (q510) wceVar.n(r510.b);
                    } else {
                        q510Var4 = q510Var2;
                    }
                    if ((i2 & 4) != 0) {
                        vxvVar2 = (vxv) wceVar.n(wxv.a);
                    }
                }
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    t05 t05Var15 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                    wceVar.R0(t05Var15);
                    objO0 = t05Var15;
                }
                t05Var4 = (t05) objO0;
                bx9 bx9Var16 = u05.a;
                ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
                vz4 vz4Var1111 = (vz4) ((nqw) t05Var2.b).getValue();
                long j11112 = vz4Var1111.a;
                ((nqw) t05Var4.b).setValue(vz4Var1111);
                ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
                vz4 vz4Var1112 = (vz4) ((nqw) t05Var2.d).getValue();
                long j11113 = vz4Var1112.a;
                ((nqw) t05Var4.d).setValue(vz4Var1112);
                ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
                ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
                ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
                vz4 vz4Var1113 = (vz4) ((nqw) t05Var2.h).getValue();
                long j11114 = vz4Var1113.a;
                ((nqw) t05Var4.h).setValue(vz4Var1113);
                vz4 vz4Var1114 = (vz4) ((nqw) t05Var2.i).getValue();
                long j11115 = vz4Var1114.a;
                ((nqw) t05Var4.i).setValue(vz4Var1114);
                vz4 vz4Var1115 = (vz4) ((nqw) t05Var2.j).getValue();
                long j11116 = vz4Var1115.a;
                ((nqw) t05Var4.j).setValue(vz4Var1115);
                ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
                vz4 vz4Var1116 = (vz4) ((nqw) t05Var2.l).getValue();
                long j11117 = vz4Var1116.a;
                ((nqw) t05Var4.l).setValue(vz4Var1116);
                ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
                lut lutVarA6 = kut.a(7, 0L, false);
                jD = t05Var4.d();
                jA = t05Var4.a();
                wceVar.F0(-2060762245);
                jA2 = u05.a(t05Var4, jA);
                if (jA2 != 16) {
                    j = jA2;
                } else {
                    j = ((vz4) wceVar.n(wa6.a)).a;
                }
                wceVar.w(false);
                t05 t05Var16 = t05Var2;
                long j11118 = ((vz4) wceVar.n(wa6.a)).a;
                jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j11118)) >= 0.5d : ((double) uq50.R(j11118)) <= 0.5d) ? 0.6f : 0.74f);
                zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
                objO1 = wceVar.o0();
                if (zG) {
                    long jD11 = t05Var4.d();
                    fB = r2j.B(jD, 0.4f, jC, jA);
                    fB2 = r2j.B(jD, 0.2f, jC, jA);
                    f = 0.4f;
                    if (fB >= 4.5f) {
                        f4 = 1.0f;
                    } else if (fB2 >= 4.5f) {
                        f = 0.2f;
                        f4 = 1.0f;
                    } else {
                        f2 = 0.2f;
                        f3 = 0.4f;
                        f4 = 1.0f;
                        while (i4 < 7) {
                            fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                            if (0.0f > fB3) {
                            }
                            if (fB3 < 0.0f) {
                                f3 = f;
                            } else {
                                f2 = f;
                            }
                            f = (f3 + f2) / 2.0f;
                        }
                    }
                    objO1 = new boy(jD11, vz4.c(jD, f));
                    wceVar.R0(objO1);
                } else {
                    long jD12 = t05Var4.d();
                    fB = r2j.B(jD, 0.4f, jC, jA);
                    fB2 = r2j.B(jD, 0.2f, jC, jA);
                    f = 0.4f;
                    if (fB >= 4.5f) {
                        f4 = 1.0f;
                    } else if (fB2 >= 4.5f) {
                        f = 0.2f;
                        f4 = 1.0f;
                    } else {
                        f2 = 0.2f;
                        f3 = 0.4f;
                        f4 = 1.0f;
                        while (i4 < 7) {
                            fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                            if (0.0f > fB3) {
                            }
                            if (fB3 < 0.0f) {
                                f3 = f;
                            } else {
                                f2 = f;
                            }
                            f = (f3 + f2) / 2.0f;
                        }
                    }
                    objO1 = new boy(jD12, vz4.c(jD, f));
                    wceVar.R0(objO1);
                }
                boy boyVar6 = (boy) objO1;
                bx9 bx9Var17 = u05.a;
                cor corVarA6 = bx9Var17.a(t05Var4);
                bx9 bx9Var18 = ka6.a;
                long j11119 = ((vz4) wceVar.n(wa6.a)).a;
                isg.c(new cor[]{corVarA6, bx9Var18.a(Float.valueOf((((t05) wceVar.n(bx9Var17)).g() ? ((double) uq50.R(j11119)) >= 0.5d : ((double) uq50.R(j11119)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA6), wxv.a.a(vxvVar2), coy.a.a(boyVar6), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
                t05Var3 = t05Var16;
                vxvVar3 = vxvVar2;
                q510Var3 = q510Var4;
            } else {
                wceVar.w0();
                vxvVar3 = vxvVar2;
                q510Var3 = q510Var2;
                t05Var3 = t05Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
            }
        }
        q510Var2 = q510Var;
        int i14 = i12 | i8;
        if ((i2 & 4) == 0) {
            vxvVar2 = vxvVar;
            if (wceVar.h(vxvVar2)) {
            }
            i3 = i14 | i10;
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i2 & 1) != 0) {
                        t05Var2 = (t05) wceVar.n(u05.a);
                    }
                    if ((i2 & 2) != 0) {
                        q510Var4 = (q510) wceVar.n(r510.b);
                    } else {
                        q510Var4 = q510Var2;
                    }
                    if ((i2 & 4) != 0) {
                        vxvVar2 = (vxv) wceVar.n(wxv.a);
                    }
                } else {
                    if ((i2 & 1) != 0) {
                        t05Var2 = (t05) wceVar.n(u05.a);
                    }
                    if ((i2 & 2) != 0) {
                        q510Var4 = (q510) wceVar.n(r510.b);
                    } else {
                        q510Var4 = q510Var2;
                    }
                    if ((i2 & 4) != 0) {
                        vxvVar2 = (vxv) wceVar.n(wxv.a);
                    }
                }
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    t05 t05Var17 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                    wceVar.R0(t05Var17);
                    objO0 = t05Var17;
                }
                t05Var4 = (t05) objO0;
                bx9 bx9Var19 = u05.a;
                ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
                vz4 vz4Var1117 = (vz4) ((nqw) t05Var2.b).getValue();
                long j111110 = vz4Var1117.a;
                ((nqw) t05Var4.b).setValue(vz4Var1117);
                ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
                vz4 vz4Var1118 = (vz4) ((nqw) t05Var2.d).getValue();
                long j111111 = vz4Var1118.a;
                ((nqw) t05Var4.d).setValue(vz4Var1118);
                ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
                ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
                ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
                vz4 vz4Var1119 = (vz4) ((nqw) t05Var2.h).getValue();
                long j111112 = vz4Var1119.a;
                ((nqw) t05Var4.h).setValue(vz4Var1119);
                vz4 vz4Var11110 = (vz4) ((nqw) t05Var2.i).getValue();
                long j111113 = vz4Var11110.a;
                ((nqw) t05Var4.i).setValue(vz4Var11110);
                vz4 vz4Var11111 = (vz4) ((nqw) t05Var2.j).getValue();
                long j111114 = vz4Var11111.a;
                ((nqw) t05Var4.j).setValue(vz4Var11111);
                ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
                vz4 vz4Var11112 = (vz4) ((nqw) t05Var2.l).getValue();
                long j111115 = vz4Var11112.a;
                ((nqw) t05Var4.l).setValue(vz4Var11112);
                ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
                lut lutVarA7 = kut.a(7, 0L, false);
                jD = t05Var4.d();
                jA = t05Var4.a();
                wceVar.F0(-2060762245);
                jA2 = u05.a(t05Var4, jA);
                if (jA2 != 16) {
                    j = jA2;
                } else {
                    j = ((vz4) wceVar.n(wa6.a)).a;
                }
                wceVar.w(false);
                t05 t05Var18 = t05Var2;
                long j111116 = ((vz4) wceVar.n(wa6.a)).a;
                jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j111116)) >= 0.5d : ((double) uq50.R(j111116)) <= 0.5d) ? 0.6f : 0.74f);
                zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
                objO1 = wceVar.o0();
                if (zG) {
                    long jD13 = t05Var4.d();
                    fB = r2j.B(jD, 0.4f, jC, jA);
                    fB2 = r2j.B(jD, 0.2f, jC, jA);
                    f = 0.4f;
                    if (fB >= 4.5f) {
                        f4 = 1.0f;
                    } else if (fB2 >= 4.5f) {
                        f = 0.2f;
                        f4 = 1.0f;
                    } else {
                        f2 = 0.2f;
                        f3 = 0.4f;
                        f4 = 1.0f;
                        while (i4 < 7) {
                            fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                            if (0.0f > fB3) {
                            }
                            if (fB3 < 0.0f) {
                                f3 = f;
                            } else {
                                f2 = f;
                            }
                            f = (f3 + f2) / 2.0f;
                        }
                    }
                    objO1 = new boy(jD13, vz4.c(jD, f));
                    wceVar.R0(objO1);
                } else {
                    long jD14 = t05Var4.d();
                    fB = r2j.B(jD, 0.4f, jC, jA);
                    fB2 = r2j.B(jD, 0.2f, jC, jA);
                    f = 0.4f;
                    if (fB >= 4.5f) {
                        f4 = 1.0f;
                    } else if (fB2 >= 4.5f) {
                        f = 0.2f;
                        f4 = 1.0f;
                    } else {
                        f2 = 0.2f;
                        f3 = 0.4f;
                        f4 = 1.0f;
                        while (i4 < 7) {
                            fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                            if (0.0f > fB3) {
                            }
                            if (fB3 < 0.0f) {
                                f3 = f;
                            } else {
                                f2 = f;
                            }
                            f = (f3 + f2) / 2.0f;
                        }
                    }
                    objO1 = new boy(jD14, vz4.c(jD, f));
                    wceVar.R0(objO1);
                }
                boy boyVar7 = (boy) objO1;
                bx9 bx9Var110 = u05.a;
                cor corVarA7 = bx9Var110.a(t05Var4);
                bx9 bx9Var111 = ka6.a;
                long j111117 = ((vz4) wceVar.n(wa6.a)).a;
                isg.c(new cor[]{corVarA7, bx9Var111.a(Float.valueOf((((t05) wceVar.n(bx9Var110)).g() ? ((double) uq50.R(j111117)) >= 0.5d : ((double) uq50.R(j111117)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA7), wxv.a.a(vxvVar2), coy.a.a(boyVar7), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
                t05Var3 = t05Var18;
                vxvVar3 = vxvVar2;
                q510Var3 = q510Var4;
            } else {
                wceVar.w0();
                vxvVar3 = vxvVar2;
                q510Var3 = q510Var2;
                t05Var3 = t05Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
            }
        }
        vxvVar2 = vxvVar;
        i3 = i14 | i10;
        if ((i & 3072) == 0) {
            if (wceVar.j(gh5Var)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if ((i2 & 1) != 0) {
                    t05Var2 = (t05) wceVar.n(u05.a);
                }
                if ((i2 & 2) != 0) {
                    q510Var4 = (q510) wceVar.n(r510.b);
                } else {
                    q510Var4 = q510Var2;
                }
                if ((i2 & 4) != 0) {
                    vxvVar2 = (vxv) wceVar.n(wxv.a);
                }
            } else {
                if ((i2 & 1) != 0) {
                    t05Var2 = (t05) wceVar.n(u05.a);
                }
                if ((i2 & 2) != 0) {
                    q510Var4 = (q510) wceVar.n(r510.b);
                } else {
                    q510Var4 = q510Var2;
                }
                if ((i2 & 4) != 0) {
                    vxvVar2 = (vxv) wceVar.n(wxv.a);
                }
            }
            wceVar.x();
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                t05 t05Var19 = new t05(t05Var2.d(), ((vz4) ((nqw) t05Var2.b).getValue()).a, t05Var2.e(), ((vz4) ((nqw) t05Var2.d).getValue()).a, t05Var2.a(), t05Var2.f(), t05Var2.b(), ((vz4) ((nqw) t05Var2.h).getValue()).a, ((vz4) ((nqw) t05Var2.i).getValue()).a, ((vz4) ((nqw) t05Var2.j).getValue()).a, t05Var2.c(), ((vz4) ((nqw) t05Var2.l).getValue()).a, t05Var2.g());
                wceVar.R0(t05Var19);
                objO0 = t05Var19;
            }
            t05Var4 = (t05) objO0;
            bx9 bx9Var112 = u05.a;
            ((nqw) t05Var4.a).setValue(new vz4(t05Var2.d()));
            vz4 vz4Var11113 = (vz4) ((nqw) t05Var2.b).getValue();
            long j111118 = vz4Var11113.a;
            ((nqw) t05Var4.b).setValue(vz4Var11113);
            ((nqw) t05Var4.c).setValue(new vz4(t05Var2.e()));
            vz4 vz4Var11114 = (vz4) ((nqw) t05Var2.d).getValue();
            long j111119 = vz4Var11114.a;
            ((nqw) t05Var4.d).setValue(vz4Var11114);
            ((nqw) t05Var4.e).setValue(new vz4(t05Var2.a()));
            ((nqw) t05Var4.f).setValue(new vz4(t05Var2.f()));
            ((nqw) t05Var4.g).setValue(new vz4(t05Var2.b()));
            vz4 vz4Var11115 = (vz4) ((nqw) t05Var2.h).getValue();
            long j1111110 = vz4Var11115.a;
            ((nqw) t05Var4.h).setValue(vz4Var11115);
            vz4 vz4Var11116 = (vz4) ((nqw) t05Var2.i).getValue();
            long j1111111 = vz4Var11116.a;
            ((nqw) t05Var4.i).setValue(vz4Var11116);
            vz4 vz4Var11117 = (vz4) ((nqw) t05Var2.j).getValue();
            long j1111112 = vz4Var11117.a;
            ((nqw) t05Var4.j).setValue(vz4Var11117);
            ((nqw) t05Var4.k).setValue(new vz4(t05Var2.c()));
            vz4 vz4Var11118 = (vz4) ((nqw) t05Var2.l).getValue();
            long j1111113 = vz4Var11118.a;
            ((nqw) t05Var4.l).setValue(vz4Var11118);
            ((nqw) t05Var4.m).setValue(Boolean.valueOf(t05Var2.g()));
            lut lutVarA8 = kut.a(7, 0L, false);
            jD = t05Var4.d();
            jA = t05Var4.a();
            wceVar.F0(-2060762245);
            jA2 = u05.a(t05Var4, jA);
            if (jA2 != 16) {
                j = jA2;
            } else {
                j = ((vz4) wceVar.n(wa6.a)).a;
            }
            wceVar.w(false);
            t05 t05Var110 = t05Var2;
            long j1111114 = ((vz4) wceVar.n(wa6.a)).a;
            jC = vz4.c(j, (((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j1111114)) >= 0.5d : ((double) uq50.R(j1111114)) <= 0.5d) ? 0.6f : 0.74f);
            zG = wceVar.g(jD) | wceVar.g(jA) | wceVar.g(jC);
            objO1 = wceVar.o0();
            if (zG) {
                long jD15 = t05Var4.d();
                fB = r2j.B(jD, 0.4f, jC, jA);
                fB2 = r2j.B(jD, 0.2f, jC, jA);
                f = 0.4f;
                if (fB >= 4.5f) {
                    f4 = 1.0f;
                } else if (fB2 >= 4.5f) {
                    f = 0.2f;
                    f4 = 1.0f;
                } else {
                    f2 = 0.2f;
                    f3 = 0.4f;
                    f4 = 1.0f;
                    while (i4 < 7) {
                        fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                        if (0.0f > fB3) {
                        }
                        if (fB3 < 0.0f) {
                            f3 = f;
                        } else {
                            f2 = f;
                        }
                        f = (f3 + f2) / 2.0f;
                    }
                }
                objO1 = new boy(jD15, vz4.c(jD, f));
                wceVar.R0(objO1);
            } else {
                long jD16 = t05Var4.d();
                fB = r2j.B(jD, 0.4f, jC, jA);
                fB2 = r2j.B(jD, 0.2f, jC, jA);
                f = 0.4f;
                if (fB >= 4.5f) {
                    f4 = 1.0f;
                } else if (fB2 >= 4.5f) {
                    f = 0.2f;
                    f4 = 1.0f;
                } else {
                    f2 = 0.2f;
                    f3 = 0.4f;
                    f4 = 1.0f;
                    while (i4 < 7) {
                        fB3 = (r2j.B(jD, f, jC, jA) / 4.5f) - 1.0f;
                        if (0.0f > fB3) {
                        }
                        if (fB3 < 0.0f) {
                            f3 = f;
                        } else {
                            f2 = f;
                        }
                        f = (f3 + f2) / 2.0f;
                    }
                }
                objO1 = new boy(jD16, vz4.c(jD, f));
                wceVar.R0(objO1);
            }
            boy boyVar8 = (boy) objO1;
            bx9 bx9Var113 = u05.a;
            cor corVarA8 = bx9Var113.a(t05Var4);
            bx9 bx9Var114 = ka6.a;
            long j1111115 = ((vz4) wceVar.n(wa6.a)).a;
            isg.c(new cor[]{corVarA8, bx9Var114.a(Float.valueOf((((t05) wceVar.n(bx9Var113)).g() ? ((double) uq50.R(j1111115)) >= 0.5d : ((double) uq50.R(j1111115)) <= 0.5d) ? 0.87f : f4)), tig.a.a(lutVarA8), wxv.a.a(vxvVar2), coy.a.a(boyVar8), r510.b.a(q510Var4)}, szr.K(496803446, wceVar, new voh(q510Var4, gh5Var, (byte) 20)), wceVar, 56);
            t05Var3 = t05Var110;
            vxvVar3 = vxvVar2;
            q510Var3 = q510Var4;
        } else {
            wceVar.w0();
            vxvVar3 = vxvVar2;
            q510Var3 = q510Var2;
            t05Var3 = t05Var2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((byte) 3, i, i2, (Object) t05Var3, (Object) q510Var3, (Object) vxvVar3, (Object) gh5Var);
        }
    }

    public static void i0(String str, boolean z) throws zzaz {
        if (!z) {
            throw zzaz.a(null, str);
        }
    }

    public static final void j(iam iamVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(415284595);
        byte b = 4;
        int i2 = (wceVar.h(iamVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            e(iamVar.b, wceVar, 0);
            c(iamVar.a, wceVar, 0);
            t(iamVar.c, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(iamVar, i, b);
        }
    }

    public static final void k(mvo mvoVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-623431775);
        byte b = 16;
        int i2 = (wceVar.h(mvoVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(py8.d), phw.e(o7lVar, 1.0f), na4.Lg, oa4.Outline, null, null, szr.K(-880642007, wceVar, new pqg(mvoVar, b)), wceVar, 12586368, SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(mvoVar, o7lVar, i, (byte) 25);
        }
    }

    public static final void l(v6p v6pVar, wkb wkbVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        float f;
        l7l l7lVar;
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2130097975);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(v6pVar) : wceVar.j(v6pVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(wkbVar) : wceVar.j(wkbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            t2j t2jVar = v6pVar.i;
            zcp zcpVar = v6pVar.j;
            if (t2jVar != null) {
                if (t2jVar instanceof t6p) {
                    wceVar.F0(142109917);
                    wceVar.w(false);
                    f = 1.5f;
                } else if (t2jVar instanceof u6p) {
                    wceVar.F0(1078463267);
                    Configuration configuration = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
                    f = ((float) configuration.screenWidthDp) / ((float) configuration.screenHeightDp) <= 0.47368422f ? 0.7017544f : 0.85714287f;
                    wceVar.w(false);
                }
                o7l o7lVarC = androidx.compose.foundation.b.c(hzg.i(jq6.n(f, o7lVarE, false), pwt.b(16.0f)), false, null, null, function0, 15);
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(o7lVarC, ry8.d.d(wceVar), bb20.k);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarN);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                t2j t2jVar2 = v6pVar.i;
                if (t2jVar2 != null) {
                    if (t2jVar2 instanceof t6p) {
                        wceVar.F0(-970028227);
                        n(v6pVar, wceVar, 8 | (i2 & 14));
                        wceVar.w(false);
                    } else if (t2jVar2 instanceof u6p) {
                        wceVar.F0(-970026009);
                        o(v6pVar, wkbVar, wceVar, 8 | (i2 & 14) | (i2 & SyslogConstants.LOG_ALERT));
                        wceVar.w(false);
                    }
                    b(wceVar, 0);
                    boolean z2 = v6pVar.l;
                    l7l l7lVar2 = l7l.b;
                    fk3 fk3Var = fk3.a;
                    if (z2) {
                        wceVar.F0(-970020366);
                        if (zcpVar == null) {
                            wceVar.F0(-5860273);
                            wceVar.w(false);
                            l7lVar = l7lVar2;
                            z = false;
                        } else {
                            wceVar.F0(-5860272);
                            pm9 pm9Var = zcpVar.a;
                            py8 py8Var = py8.d;
                            a8g a8gVar = a8g.SMALL;
                            o7l o7lVarA = fk3Var.a(l7lVar2, jy9.e);
                            zfx.b.getClass();
                            z = false;
                            l7lVar = l7lVar2;
                            yg8.f(pm9Var, py8Var, a8gVar, function1, ut3.F0(o7lVarA, y29.E), false, wceVar, (i2 & 7168) | 384, 32);
                            wceVar.w(false);
                        }
                        wceVar.w(z);
                    } else {
                        i2 = i2;
                        l7lVar = l7lVar2;
                        fk3Var = fk3Var;
                        wceVar.F0(-5374657);
                        wceVar.w(false);
                    }
                    q(v6pVar, fk3Var.a(l7lVar, jy9.i), wceVar, 8 | (i2 & 14));
                    wceVar.w(true);
                }
                throw yjx.p(wceVar, -970030401, false);
            }
            throw yjx.p(wceVar, 1078458716, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) v6pVar, (Object) wkbVar, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 0);
        }
    }

    public static final void m(v6p v6pVar, lse lseVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        wce wceVar;
        long j;
        Continuation continuation;
        v6pVar.getClass();
        lseVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(375373774);
        int i4 = 2;
        int i5 = (wceVar2.j(v6pVar) ? 4 : 2) | i | (wceVar2.h(lseVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i5 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 = i5 | 24576;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i5 | (wceVar2.h(o7lVar2) ? 16384 : 8192);
        }
        int i7 = i3;
        if (wceVar2.t0(i7 & 1, (i7 & 9363) != 9362)) {
            o7l o7lVar3 = i6 != 0 ? l7l.b : o7lVar2;
            long j2 = v6pVar.a;
            boolean zG = wceVar2.g(j2);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zG || objO0 == pk5Var) {
                iop iopVar = lseVar.b;
                ece eceVar = ece.Top;
                eceVar.getClass();
                j = j2;
                continuation = null;
                objO0 = p45.G(new ced(new rj4(new cgu(new so8((Object) iopVar, j, (Object) eceVar, (Continuation) null, (byte) 6)), lseVar, j2, (byte) 1), new cb9(i4, continuation, (byte) 5)), lseVar.d);
                wceVar2.R0(objO0);
            } else {
                j = j2;
                continuation = null;
            }
            uhl uhlVarC0 = ut3.c0((ycd) objO0, ukb.a, null, wceVar2, 48, 2);
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            q6p q6pVar = new q6p(j);
            int i8 = i7 & 14;
            boolean zJ = wceVar2.j(context) | (i8 == 4 || wceVar2.j(v6pVar));
            Object objO1 = wceVar2.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new rhm(context, v6pVar, continuation, (byte) 23);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, q6pVar, (Function2) objO1);
            wceVar = wceVar2;
            o7lVar2 = o7lVar3;
            l(v6pVar, (wkb) uhlVarC0.getValue(), function0, function1, o7lVar2, wceVar, 8 | i8 | (i7 & 896) | (i7 & 7168) | (57344 & i7));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y4b((Object) v6pVar, (Object) lseVar, function0, (b4e) function1, o7lVar2, i, i2, (byte) 2);
        }
    }

    public static final void n(v6p v6pVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1461566574);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(v6pVar) : wceVar.j(v6pVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = v6pVar.b;
            p45.c(pcgVar.a(), null, phw.d(l7l.b, 1.0f), null, ofj.g, wceVar, 1573296, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(v6pVar, i, (byte) 24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(v6p v6pVar, wkb wkbVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        byte b;
        Object zx5Var;
        wkb wkbVar2;
        pp00 pp00Var;
        pk5 pk5Var;
        yp8 yp8Var;
        o7l o7lVar;
        wkb wkbVar3 = wkbVar;
        vlf vlfVar = vlf.t;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1549456883);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(v6pVar) : wceVar2.j(v6pVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(wkbVar3) : wceVar2.j(wkbVar3) ? 32 : 16;
        }
        boolean z = false;
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var2) {
                objO1 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var2) {
                objO2 = new vpo(HttpConstants.CR);
                wceVar2.R0(objO2);
            }
            yp8 yp8VarB = k0p.b(0, 384, 3, wceVar2, (Function0) objO2);
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var2) {
                objO3 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO3);
            }
            uhl uhlVar3 = (uhl) objO3;
            Boolean bool = (Boolean) uhlVar3.getValue();
            bool.getClass();
            pp00 pp00VarF0 = hzg.f0(bool, null, wceVar2, 48, 0);
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var2) {
                objO4 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO4);
            }
            uhl uhlVar4 = (uhl) objO4;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var2) {
                objO5 = new g71(uhlVar4, (byte) 7, z);
                wceVar2.R0(objO5);
            }
            v5g.v((Function2) objO5, wceVar2, 6);
            Boolean bool2 = (Boolean) uhlVar2.getValue();
            bool2.booleanValue();
            Boolean bool3 = (Boolean) uhlVar4.getValue();
            bool3.booleanValue();
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar2.j(wkbVar3));
            Object objO6 = wceVar2.o0();
            if (z2 || objO6 == pk5Var2) {
                wkbVar2 = wkbVar3;
                pp00Var = pp00VarF0;
                pk5Var = pk5Var2;
                yp8Var = yp8VarB;
                zx5Var = new zx5(wkbVar2, uhlVar4, uhlVar2, uhlVar3, null, (byte) 15);
                wceVar2.R0(zx5Var);
            } else {
                wkbVar2 = wkbVar3;
                pp00Var = pp00VarF0;
                pk5Var = pk5Var2;
                zx5Var = objO6;
                yp8Var = yp8VarB;
            }
            isg.l(bool2, wkbVar2, bool3, (Function2) zx5Var, wceVar2);
            Object objJ0 = pp00Var.a.j0();
            boolean zH = wceVar2.h(pp00Var) | wceVar2.h(yp8Var);
            Object objO7 = wceVar2.o0();
            if (zH || objO7 == pk5Var) {
                o7lVar = null;
                objO7 = new ibd(pp00Var, yp8Var, 0 == true ? 1 : 0, (byte) 23);
                wceVar2.R0(objO7);
            } else {
                o7lVar = null;
            }
            isg.k(wceVar2, objJ0, (Function2) objO7);
            if (wkbVar2 != null) {
                if (wkbVar2 instanceof ukb) {
                    wceVar2.F0(1325641022);
                    p(o7lVar, wceVar2, 0);
                    wceVar2.w(false);
                    wkbVar3 = wkbVar2;
                    wceVar = wceVar2;
                    b = 2;
                } else if (wkbVar2 instanceof vkb) {
                    wceVar2.F0(-1854663605);
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    Object objO8 = wceVar2.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new edc(uhlVar2, (byte) 27);
                        wceVar2.R0(objO8);
                    }
                    o7l o7lVarL = oy2.L(o7lVarD, false, 30, (Function1) objO8);
                    wkbVar3 = wkbVar2;
                    b = 2;
                    ln1.c(yp8Var, o7lVarL, null, null, 0, 0.0f, null, null, false, null, null, null, null, szr.K(142969003, wceVar2, new zjf(wkbVar3, yp8Var, uhlVar, uhlVar2, v6pVar, (byte) 2)), wceVar2, 100663296, 24576, 16124);
                    wceVar = wceVar2;
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar2, 1325639930, false);
        }
        wceVar = wceVar2;
        b = 2;
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(v6pVar, wkbVar3, i, b);
        }
    }

    public static final void p(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(64627190);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-890992031, wceVar, new gsn((byte) 16)), wceVar, 48, 1);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 8);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void q(v6p v6pVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1931767505);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(v6pVar) : wceVar.j(v6pVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String str = v6pVar.c;
            String str2 = v6pVar.m;
            boolean zH = wceVar.h(str);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarM = ga20.m(ut3.H0(o7lVar, f, 0.0f, 2), 2.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarM);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(v6pVar.c);
            f29 f29Var = f29.d;
            riy riyVar = ((Boolean) uhlVar.getValue()).booleanValue() ? riy.Size300 : riy.Size400;
            boolean zH2 = wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new edc(uhlVar, (byte) 26);
                wceVar.R0(objO1);
            }
            vlfVar.y(apyVarF, null, null, f29Var, riyVar, (Function1) objO1, null, 2, 3, null, wceVar, 113246208, 0, 582);
            float f2 = y29.A;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13));
            vlfVar.I(v6pVar.h ? dpy.f(str2) : dpy.e(R.string.collection_park_card_subtext, dpy.f(String.valueOf(v6pVar.d)), dpy.f(str2)), null, null, f29Var, uiy.Size100, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13));
            b = 1;
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(v6pVar, o7lVar, i, b);
        }
    }

    public static final void r(Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(641533874);
        byte b = 1;
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            Unit unit = Unit.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new gud(function0, null, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            ss4.i.s(new bpy(R.string.gallery_report_photo_confirmation), null, null, fos.d, null, null, null, wceVar, 3072, 118);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 7);
        }
    }

    public static final void s(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1566920361);
        byte b = 4;
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            bpy bpyVar = new bpy(R.string.report);
            boolean z2 = (i2 & 14) == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new kw1(uhlVar, function0, (byte) 11);
                wceVar.R0(objO1);
            }
            tfg tfgVarG = isg.G(new dk6(new ak6[]{new bk6(bpyVar, null, null, null, null, null, null, null, (Function0) objO1, 510)}));
            int i3 = ok6.a;
            nk6 nk6Var = nk6.a;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new vyp(uhlVar, b);
                wceVar.R0(objO2);
            }
            nk6Var.a(tfgVarG, o7lVar, null, null, uhlVar, (Function0) objO2, szr.K(682648103, wceVar, new g71(uhlVar, (byte) 8, z)), wceVar, (i2 & SyslogConstants.LOG_ALERT) | 1794048, 12);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i, (byte) 23);
        }
    }

    public static final void t(List list, rk5 rk5Var, int i) {
        f6s f6sVarE;
        d01 d01Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1622694384);
        int i2 = (wceVar.h(list) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            LineString lineStringQ = s7j.Q(list);
            if (lineStringQ == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    d01Var = new d01(list, i, (byte) 5);
                }
            } else {
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                String str = (String) objO0;
                boolean zH = wceVar.h(null);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new xje(str);
                    wceVar.R0(objO1);
                }
                xje xjeVar = (xje) objO1;
                xjeVar.j(new lje(gfj.m0(a.c(Feature.fromGeometry(lineStringQ)))));
                wceVar.G0(986585308);
                wceVar.G0(-492369756);
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = jg3.f(d6e.t("COMPOSE_LAYER_ID_line", '_'), wceVar);
                }
                wceVar.w(false);
                String str2 = (String) objO2;
                wceVar.G0(-492369756);
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new ybi();
                    wceVar.R0(objO3);
                }
                wceVar.w(false);
                ybi ybiVar = (ybi) objO3;
                ((nqw) ybiVar.r).setValue(new s05(uq50.c(4294919236L)));
                ((nqw) ybiVar.X).setValue(new rl9(3.0d));
                ((nqw) ybiVar.L).setValue(new rl9(0.66d));
                Unit unit = Unit.a;
                yqk.l(xjeVar, str2, ybiVar, wceVar, 8);
                wceVar.w(false);
            }
            f6sVarE.d = d01Var;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            d01Var = new d01(list, i, (byte) 6);
            f6sVarE.d = d01Var;
        }
    }

    public static final void u(final r3c r3cVar, final e1i e1iVar, final tfg tfgVar, final deb debVar, final ygz ygzVar, final osy osyVar, final lse lseVar, final Function0 function0, final boolean z, final Function0 function1, final Function0 function2, final Function1 function3, final Function2 function4, final Function2 function5, final Function1 function6, final Function0 function7, final Function1 function8, final Function0 function9, o7l o7lVar, final Function1 function10, final Function1 function11, final Function1 function12, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar;
        final o7l o7lVar2;
        byte b;
        r3cVar.getClass();
        ygzVar.getClass();
        osyVar.getClass();
        lseVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1592948118);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(r3cVar) : wceVar2.j(r3cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(e1iVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(tfgVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(debVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar2.h(ygzVar) : wceVar2.j(ygzVar) ? 16384 : 8192;
        }
        int i3 = i & 196608;
        int i4 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i3 == 0) {
            i2 |= (i & 262144) == 0 ? wceVar2.h(osyVar) : wceVar2.j(osyVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= (i & 2097152) == 0 ? wceVar2.h(lseVar) : wceVar2.j(lseVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar2.j(function0) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar2.i(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar2.j(function1) ? 536870912 : 268435456;
        }
        int i5 = i2;
        int i6 = (wceVar2.j(function2) ? 4 : 2) | (wceVar2.j(function3) ? 32 : 16) | (wceVar2.j(function4) ? 256 : 128) | (wceVar2.j(function5) ? 2048 : 1024) | (wceVar2.j(function6) ? 16384 : 8192);
        if (wceVar2.j(function7)) {
            i4 = 131072;
        }
        int i7 = i6 | i4 | (wceVar2.j(function8) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function9) ? 8388608 : 4194304) | 100663296 | (wceVar2.j(function10) ? 536870912 : 268435456);
        int i8 = (wceVar2.j(function11) ? 4 : 2) | (wceVar2.j(function12) ? 32 : 16);
        if (wceVar2.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 19) == 18) ? false : true)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new sd1(e1iVar, (byte) 15));
                wceVar2.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            Boolean bool = (Boolean) w5xVar.getValue();
            bool.getClass();
            boolean z2 = (i7 & 3670016) == 1048576;
            Object objO1 = wceVar2.o0();
            boolean z3 = z2;
            Continuation continuation = null;
            if (z3 || objO1 == pk5Var) {
                b = 1;
                objO1 = new rbf(function8, w5xVar, continuation, b);
                wceVar2.R0(objO1);
            } else {
                b = 1;
            }
            isg.k(wceVar2, bool, (Function2) objO1);
            Boolean boolValueOf = Boolean.valueOf(r3cVar.f);
            byte b2 = ((i5 & 14) == 4 || ((i5 & 8) != 0 && wceVar2.j(r3cVar))) ? b : (byte) 0;
            int i9 = i5 & SyslogConstants.LOG_ALERT;
            int i10 = (i9 == 32 ? b : (byte) 0) | b2 | ((i7 & 458752) == 131072 ? 1 : 0);
            Object objO2 = wceVar2.o0();
            if (i10 != 0 || objO2 == pk5Var) {
                gmq gmqVar = new gmq((Object) r3cVar, (Object) e1iVar, (Object) function7, (Continuation) null, (byte) 15);
                wceVar2.R0(gmqVar);
                objO2 = gmqVar;
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO2);
            int i11 = i5 >> 6;
            int i12 = i5 >> 3;
            int i13 = (i11 & 57344) | (i11 & 14) | i9 | (i11 & 896) | (i11 & 7168) | ((i5 << 6) & 458752) | (i12 & 3670016) | (i12 & 29360128) | (i12 & 234881024) | ((i7 << 27) & 1879048192);
            int i14 = i7 >> 9;
            int i15 = ((i7 >> 3) & 8190) | (57344 & i14) | 196608 | (i14 & 3670016);
            int i16 = i8 << 21;
            wceVar = wceVar2;
            dl5.n(tfgVar, e1iVar, ygzVar, osyVar, lseVar, debVar, function0, z, function1, function2, function3, function4, function5, function6, function9, function10, function11, function12, wceVar, i13, i15 | (i16 & 29360128) | (i16 & 234881024));
            o7lVar2 = l7l.b;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: mct
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    s2j.u(r3cVar, e1iVar, tfgVar, debVar, ygzVar, osyVar, lseVar, function0, z, function1, function2, function3, function4, function5, function6, function7, function8, function9, o7lVar2, function10, function11, function12, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void v(jdu jduVar, String str, Function1 function1, Function0 function0, a3v a3vVar, Function1 function2, kmd kmdVar, vmd vmdVar, long j, rk5 rk5Var, int i) {
        int i2;
        Function1 function3;
        Function0 function4;
        vmd vmdVar2;
        long j2;
        str.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        kmdVar.getClass();
        vmdVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(735721640);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(jduVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i2 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i & 3072) == 0) {
            function4 = function0;
            i2 |= wceVar.j(function4) ? 2048 : 1024;
        } else {
            function4 = function0;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(a3vVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? wceVar.h(kmdVar) : wceVar.j(kmdVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            vmdVar2 = vmdVar;
            i2 |= wceVar.h(vmdVar2) ? 8388608 : 4194304;
        } else {
            vmdVar2 = vmdVar;
        }
        if ((100663296 & i) == 0) {
            j2 = j;
            i2 |= wceVar.g(j2) ? 67108864 : 33554432;
        } else {
            j2 = j;
        }
        if (wceVar.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            o7l o7lVarJ = hzg.j(jduVar.a(1.0f, l7l.b, true));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = i2 >> 9;
            vmd vmdVar3 = vmdVar2;
            F(str, function3, function4, kmdVar, vmdVar3, function2, j2, wceVar, ((i2 >> 3) & 1022) | (i3 & 7168) | (i3 & 57344) | (458752 & i2) | (3670016 & (i2 >> 6)));
            if (str.length() != 0 || a3vVar == null) {
                wceVar.F0(-167582636);
                wceVar.w(false);
            } else {
                wceVar.F0(-167704683);
                f(a3vVar, wceVar, ((i2 >> 12) & 14) | 48);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l2v(jduVar, str, function1, function0, a3vVar, function2, kmdVar, vmdVar, j, i);
        }
    }

    public static final void w(tfg tfgVar, cpy cpyVar, l3w l3wVar, Function1 function1, Function0 function0, Function0 function2, rk5 rk5Var, int i) {
        l3wVar.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(811677001);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.h(l3wVar) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            boolean z = ((458752 & i2) == 131072) | ((57344 & i2) == 16384) | ((i2 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new qks(function2, function0, function1, (byte) 15);
                wceVar.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new qhv(HttpConstants.CR);
                wceVar.R0(objO1);
            }
            vzd.i(l3wVar, function3, (Function1) objO1, szr.K(-462165324, wceVar, new xun(tfgVar, cpyVar, (byte) 24)), wceVar, ((i2 >> 6) & 14) | 27648);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(tfgVar, cpyVar, l3wVar, function1, function0, function2, i, (byte) 29);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void x(x89 x89Var, int i, v7x v7xVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        String strC;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-40485041);
        int i3 = i2 | (wceVar.h(x89Var) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | (wceVar.f(v7xVar.ordinal()) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            cpy cpyVar = x89Var.b;
            v89 v89Var = x89Var.c;
            String strC2 = cpyVar.c(wceVar, 0);
            String strC3 = "";
            if (v89Var instanceof u89) {
                wceVar.F0(1840432919);
                u89 u89Var = (u89) v89Var;
                String strC4 = u89Var.a.c(wceVar, 0);
                cpy cpyVar2 = u89Var.c;
                String strC5 = null;
                if (cpyVar2 == null) {
                    wceVar.F0(1840532738);
                    wceVar.w(false);
                    strC = null;
                } else {
                    wceVar.F0(-771911969);
                    strC = cpyVar2.c(wceVar, 0);
                    wceVar.w(false);
                }
                if (strC == null) {
                    wceVar.F0(1840594243);
                    cpy cpyVar3 = u89Var.b;
                    if (cpyVar3 == null) {
                        wceVar.F0(1840594242);
                    } else {
                        wceVar.F0(-771909985);
                        strC5 = cpyVar3.c(wceVar, 0);
                    }
                    wceVar.w(false);
                    wceVar.w(false);
                    strC = strC5;
                } else {
                    wceVar.F0(-771912620);
                    wceVar.w(false);
                }
                strC3 = strC4 + ServerSentEventKt.SPACE + (strC != null ? strC : "");
                wceVar.w(false);
            } else if (v89Var instanceof s89) {
                wceVar.F0(1840737525);
                strC3 = p9q.T(((s89) v89Var).a, riy.Size400, wceVar, 48).c(wceVar, 0);
                wceVar.w(false);
            } else {
                if (!(v89Var instanceof t89)) {
                    throw yjx.p(wceVar, -771917420, false);
                }
                wceVar.F0(1840893734);
                wceVar.F0(1840915650);
                wceVar.w(false);
                wceVar.w(false);
            }
            String strO = d6e.o(strC2, ", ", strC3);
            boolean zH = wceVar.h(strO);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new nln(strO, (byte) 26);
                wceVar.R0(objO0);
            }
            o7lVar2 = o7lVar;
            o7l o7lVarB = yhv.b(o7lVar2, (Function1) objO0);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i4 = i3 & 896;
            z(v89Var, "trail_details_stat_" + i + "_value", v7xVar, wceVar, i4);
            e78.d(wceVar, phw.g(l7l.b, y29.A));
            y(x89Var.b, d6e.h(i, "trail_details_stat_", "_label"), v7xVar, wceVar, i4);
            wceVar.w(true);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 17, i, i2, o7lVar2, x89Var, v7xVar);
        }
    }

    public static final void y(cpy cpyVar, String str, v7x v7xVar, rk5 rk5Var, int i) {
        cpy cpyVar2;
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(258704399);
        if ((i & 6) == 0) {
            cpyVar2 = cpyVar;
            i2 = (wceVar2.h(cpyVar2) ? 4 : 2) | i;
        } else {
            cpyVar2 = cpyVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.f(v7xVar.ordinal()) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            vlf vlfVar = vlf.u;
            uiy labelTextStyle$shared_details_ui_stats = v7xVar.getLabelTextStyle$shared_details_ui_stats();
            int labelMaxLines$shared_details_ui_stats = v7xVar.getLabelMaxLines$shared_details_ui_stats();
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            vlfVar.I(cpyVar2, e78.T(l7l.b, str), null, o29.d, labelTextStyle$shared_details_ui_stats, 2, labelMaxLines$shared_details_ui_stats, null, null, null, wceVar, (i2 & 14) | 196608, 0, 900);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) cpyVar, str, v7xVar, i, (byte) 19);
        }
    }

    public static final void z(v89 v89Var, String str, v7x v7xVar, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        l7l l7lVar;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1182581329);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(v89Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.f(v7xVar.ordinal()) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ja3 ja3Var = jy9.n;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarB = phw.b(e78.T(l7lVar2, str), 0.0f, v7xVar.m655getValueMinHeightD9Ej5fM$shared_details_ui_stats(), 1);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (v89Var instanceof t89) {
                wceVar.F0(1669205378);
                ofj ofjVar = ofj.p;
                x8g x8gVar = ((t89) v89Var).a;
                m8g iconSize$shared_details_ui_stats = v7xVar.getIconSize$shared_details_ui_stats();
                mx8 mx8Var = zfx.a;
                z = false;
                ofjVar.o(x8gVar, null, null, iconSize$shared_details_ui_stats, l29.d, wceVar, 48, 4);
                wceVar.w(false);
                l7lVar = l7lVar2;
            } else {
                z = false;
                boolean z2 = v89Var instanceof u89;
                kdu kduVar = kdu.a;
                if (z2) {
                    wceVar.F0(1669481247);
                    int i3 = z7x.a[v7xVar.ordinal()];
                    if (i3 == 1) {
                        l7lVar = l7lVar2;
                        wceVar.F0(1669928639);
                        vlfVar.J(((u89) v89Var).a, kduVar.a(1.0f, l7lVar, false), null, null, viy.Size100, 2, 1, null, null, null, wceVar, 1794048, 908);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        if (i3 != 2) {
                            throw yjx.p(wceVar, 1439327555, false);
                        }
                        wceVar.F0(1669562219);
                        l7lVar = l7lVar2;
                        vlfVar.y(((u89) v89Var).a, kduVar.a(1.0f, l7lVar2, false), null, null, riy.Size200, null, null, 2, 1, null, wceVar, 113270784, 0, 620);
                        wceVar = wceVar;
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                } else {
                    l7lVar = l7lVar2;
                    if (!(v89Var instanceof s89)) {
                        throw yjx.p(wceVar, 1439317611, false);
                    }
                    wceVar.F0(1670322990);
                    int i4 = z7x.a[v7xVar.ordinal()];
                    if (i4 == 1) {
                        wceVar.F0(1670739630);
                        qf1 qf1Var = ((s89) v89Var).a;
                        viy viyVar = viy.Size100;
                        vlfVar.J(p9q.T(qf1Var, viyVar, wceVar, 48), kduVar.a(1.0f, l7lVar, false), null, null, viyVar, 2, 1, null, null, null, wceVar, 1794048, 908);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        if (i4 != 2) {
                            throw yjx.p(wceVar, 1439354708, false);
                        }
                        wceVar.F0(1670402443);
                        qf1 qf1Var2 = ((s89) v89Var).a;
                        riy riyVar = riy.Size200;
                        vlfVar.y(p9q.T(qf1Var2, riyVar, wceVar, 48), null, null, null, riyVar, null, null, 2, 1, null, wceVar, 113270784, 0, 622);
                        wceVar = wceVar;
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                }
            }
            cpy cpyVarA = v89Var.a();
            if (cpyVarA == null) {
                wceVar.F0(1671157106);
                wceVar.w(z);
            } else {
                wceVar.F0(1671157107);
                e78.d(wceVar, phw.r(l7lVar, y29.A));
                int i5 = z7x.a[v7xVar.ordinal()];
                if (i5 == 1) {
                    wceVar.F0(1228295084);
                    wce wceVar2 = wceVar;
                    vlfVar.I(cpyVarA, null, null, null, uiy.Size100, 2, 1, null, null, null, wceVar2, 1794048, 0, 910);
                    wceVar = wceVar2;
                    wceVar.w(z);
                } else {
                    if (i5 != 2) {
                        throw yjx.p(wceVar, 39613043, z);
                    }
                    wceVar.F0(39615738);
                    wce wceVar3 = wceVar;
                    vlfVar.y(cpyVarA, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar3, 24576, 0, 1006);
                    wceVar = wceVar3;
                    wceVar.w(z);
                }
                wceVar.w(z);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) v89Var, str, v7xVar, i, (byte) 18);
        }
    }
}
