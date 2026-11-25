package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nw4 {
    public static Method m;
    public static boolean n;
    public static skd t;
    public static final fi1 a = new fi1("Auth.GOOGLE_SIGN_IN_API", new xm30(5), new rh1());
    public static final gh5 b = new gh5(false, 114524518, new qh5(14));
    public static final gh5 c = new gh5(false, 1684522317, new kh5(18));
    public static final gh5 d = new gh5(false, 1157697923, new kh5(19));
    public static final gh5 e = new gh5(false, -2135052783, new kh5(20));
    public static final gh5 f = new gh5(false, 286637083, new kh5(21));
    public static final gh5 g = new gh5(false, -1828864306, new zh5(23));
    public static final gh5 h = new gh5(false, 1689501869, new ji5((byte) 1));
    public static final gh5 i = new gh5(false, -1873289972, new ji5((byte) 2));
    public static final gh5 j = new gh5(false, -1141114517, new ji5((byte) 3));
    public static final gh5 k = new gh5(false, -2147276605, new qi5((byte) 19));
    public static final Object l = new Object();
    public static final v540 o = new v540((byte) 10);
    public static final String[] p = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};
    public static final String[] q = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};
    public static final String[] r = {"items"};
    public static final String[] s = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(y2r y2rVar, xmx xmxVar, Function1 function1, ibc ibcVar, Continuation continuation) {
        u4i u4iVar;
        Object objB;
        if (continuation instanceof u4i) {
            u4iVar = (u4i) continuation;
            int i2 = u4iVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                u4iVar.l = i2 - Level.ALL_INT;
            } else {
                u4iVar = new u4i(continuation);
            }
        } else {
            u4iVar = new u4i(continuation);
        }
        Object obj = u4iVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = u4iVar.l;
        if (i3 == 0) {
            hzg.W(obj);
            u4iVar.h = y2rVar;
            u4iVar.i = function1;
            u4iVar.j = ibcVar;
            u4iVar.l = 1;
            objB = xmxVar.b(y2rVar, u4iVar);
            if (objB == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ibcVar = u4iVar.j;
            function1 = u4iVar.i;
            y2rVar = u4iVar.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objB instanceof fct) {
            objB = null;
        }
        y20 y20Var = (y20) objB;
        if (y20Var != null) {
            return function1.invoke(y20Var);
        }
        if (y2rVar != null) {
            if (y2rVar instanceof r2r) {
                return ibcVar.c;
            }
            if (y2rVar instanceof u2r) {
                return ibcVar.b;
            }
            if (y2rVar instanceof x2r) {
                return ibcVar.a;
            }
        }
        k530.a();
        return null;
    }

    public static final void B(View view, mk5 mk5Var) {
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(mk5Var));
    }

    public static ww3 C(ArrayList arrayList, dmv dmvVar, dif difVar) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(k4q.U(((bt8) it.next()).c()));
        }
        return dl5.G(new v90(dl5.G(new w5e(new wgi(new ArrayList(arrayList2), false, pg9.b()), difVar, 5000L)), dmvVar, arrayList, (byte) 8));
    }

    public static final ax4 D(bx4 bx4Var) {
        nx10 nx10Var;
        yw4 yw4Var;
        gr10 gr10Var;
        jr10 jr10Var;
        bx4Var.getClass();
        List listA = bx4Var.getCollaborators();
        ArrayList arrayList = new ArrayList(jz4.q(10, listA));
        Iterator it = listA.iterator();
        while (true) {
            lr10 lr10Var = null;
            if (!it.hasNext()) {
                dx4 dx4VarB = bx4Var.getPageInfo();
                dx4VarB.getClass();
                Boolean boolA = dx4VarB.getHasNextPage();
                if (boolA == null) {
                    k530.f("hasNextPage is required");
                    return null;
                }
                boolean zBooleanValue = boolA.booleanValue();
                Integer numB = dx4VarB.getItemCount();
                if (numB == null) {
                    k530.f("itemCount is required");
                    return null;
                }
                int iIntValue = numB.intValue();
                Integer numE = dx4VarB.getTotalItemCount();
                if (numE == null) {
                    k530.f("totalItemCount is required");
                    return null;
                }
                int iIntValue2 = numE.intValue();
                String strD = dx4VarB.getPrevCursor();
                String str = strD == null ? "" : strD;
                String strC = dx4VarB.getNextCursor();
                return new ax4(arrayList, new cx4(iIntValue, iIntValue2, str, strC == null ? "" : strC, zBooleanValue));
            }
            mw4 mw4Var = (mw4) it.next();
            mw4Var.getClass();
            fx4 fx4VarD = mw4Var.getUser();
            if (fx4VarD != null) {
                String strB = fx4VarD.getId();
                if (strB == null) {
                    k530.f("user id is required");
                    return null;
                }
                long j2 = Long.parseLong(strB);
                Boolean boolD = fx4VarD.getPlus();
                if (boolD == null) {
                    k530.f("plus is required");
                    return null;
                }
                boolean zBooleanValue2 = boolD.booleanValue();
                String strE = fx4VarD.getSlug();
                String str2 = strE == null ? "" : strE;
                String strA = fx4VarD.getFirstName();
                String str3 = strA == null ? "" : strA;
                String strC2 = fx4VarD.getLastName();
                String str4 = strC2 == null ? "" : strC2;
                y30 y30Var = z30.Companion;
                String strF = fx4VarD.getUuid();
                y30Var.getClass();
                nx10Var = new nx10(j2, str3, str4, zBooleanValue2, str2, y30.a(strF));
            } else {
                nx10Var = null;
            }
            if (nx10Var == null) {
                k530.f("user is required");
                return null;
            }
            zw4 zw4VarC = mw4Var.getMetadata();
            if (zw4VarC != null) {
                String strA2 = zw4VarC.getOnh.MAP_MARKER_TYPE java.lang.String();
                yw4Var = new yw4(strA2 != null ? strA2 : "");
            } else {
                yw4Var = new yw4("");
            }
            yw4 yw4Var2 = yw4Var;
            List<xw4> listB = mw4Var.getLinks();
            if (listB == null) {
                k530.f("links are required");
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (xw4 xw4Var : listB) {
                xw4Var.getClass();
                String strB2 = xw4Var.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
                vw4 vw4Var = strB2 != null ? (vw4) tdi.c.get(strB2) : null;
                String strA3 = xw4Var.getHref();
                String strM390constructorimpl = strA3 != null ? cq10.m390constructorimpl(strA3) : null;
                ww4 ww4Var = (vw4Var == null || strM390constructorimpl == null) ? null : new ww4(vw4Var, strM390constructorimpl);
                if (ww4Var != null) {
                    arrayList2.add(ww4Var);
                }
            }
            f06 f06VarA = mw4Var.getConnection();
            if (f06VarA != null) {
                List listB2 = f06VarA.getStatuses();
                if (listB2 == null) {
                    k530.f("statuses are required");
                    return null;
                }
                List list = listB2;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    switch (t06.b[((w26) it2.next()).ordinal()]) {
                        case 1:
                            jr10Var = jr10.BlockedBy;
                            break;
                        case 2:
                            jr10Var = jr10.Blocking;
                            break;
                        case 3:
                            jr10Var = jr10.ContactOf;
                            break;
                        case 4:
                            jr10Var = jr10.IsContactOf;
                            break;
                        case 5:
                            jr10Var = jr10.FollowRequested;
                            break;
                        case 6:
                            jr10Var = jr10.FollowRequestedBy;
                            break;
                        case 7:
                            jr10Var = jr10.Following;
                            break;
                        case 8:
                            jr10Var = jr10.SuggestedFollow;
                            break;
                        case 9:
                            jr10Var = jr10.FollowedBy;
                            break;
                        case 10:
                            jr10Var = jr10.Dismissed;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    arrayList3.add(jr10Var);
                }
                List listA2 = f06VarA.getLinks();
                if (listA2 == null) {
                    k530.f("links are required");
                    return null;
                }
                List<y16> list2 = listA2;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                for (y16 y16Var : list2) {
                    a26 a26VarC = y16Var.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
                    if (a26VarC != null) {
                        switch (t06.a[a26VarC.ordinal()]) {
                            case 1:
                                gr10Var = gr10.Dismiss;
                                break;
                            case 2:
                                gr10Var = gr10.RequestFollow;
                                break;
                            case 3:
                                gr10Var = gr10.RequestFollowBack;
                                break;
                            case 4:
                                gr10Var = gr10.Block;
                                break;
                            case 5:
                                gr10Var = gr10.Unblock;
                                break;
                            case 6:
                                gr10Var = gr10.Unfollow;
                                break;
                            case 7:
                                gr10Var = gr10.Retract;
                                break;
                            case 8:
                                gr10Var = gr10.Accept;
                                break;
                            case 9:
                                gr10Var = gr10.Deny;
                                break;
                            case 10:
                                gr10Var = gr10.RemoveFollower;
                                break;
                            default:
                                k530.a();
                                return null;
                        }
                        if (gr10Var != null) {
                            String strA4 = y16Var.getHref();
                            if (strA4 == null) {
                                k530.f("href is required");
                                return null;
                            }
                            String strB3 = y16Var.getMethod();
                            if (strB3 == null) {
                                k530.f("method is required");
                                return null;
                            }
                            arrayList4.add(new hr10(gr10Var, strA4, strB3));
                        }
                    }
                    k530.f("rel is required");
                    return null;
                }
                lr10Var = new lr10(nx10Var, arrayList3, arrayList4, kr10.c, false);
            }
            arrayList.add(new hw4(nx10Var, arrayList2, yw4Var2, lr10Var));
        }
    }

    public static final mkl E(wqa wqaVar) {
        wqaVar.getClass();
        return new mkl(wqaVar.a, wqaVar.b, new vie(wqaVar.c, wqaVar.d, (n3l) null), wqaVar.e, wqaVar.f);
    }

    public static final k0x F(f8h f8hVar) {
        f8hVar.getClass();
        yqa yqaVar = f8hVar.a;
        long j2 = yqaVar.b;
        String str = yqaVar.c;
        n6p n6pVar = new n6p(yqaVar.d);
        boolean z = yqaVar.e;
        List list = f8hVar.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((zqa) it.next()).c));
        }
        Integer num = yqaVar.f;
        return new k0x(j2, str, n6pVar, arrayList, z, num != null ? num.intValue() : 0);
    }

    public static final Object G(jt4 jt4Var) {
        jt4Var.getClass();
        try {
            ect ectVar = gct.c;
            String strB = jt4Var.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (strB == null) {
                throw new IllegalStateException("title is required");
            }
            String strA = jt4Var.getDescription();
            if (strA == null) {
                throw new IllegalStateException("description is required");
            }
            String strC = jt4Var.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
            if (strC != null) {
                Serializable serializableU = u(strC);
                hzg.W(serializableU);
                ay ayVar = (ay) serializableU;
                if (ayVar != null) {
                    return new it4(strB, strA, ayVar);
                }
            }
            throw new IllegalStateException("type is required");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object H(osb osbVar) {
        try {
            ect ectVar = gct.c;
            msb msbVar = osbVar.b;
            ksb ksbVar = msbVar instanceof ksb ? (ksb) msbVar : null;
            if (ksbVar == null) {
                throw new IllegalStateException("geoBounds is null");
            }
            rie rieVar = new rie(ksbVar.a, ksbVar.b, ksbVar.d, ksbVar.c);
            wrb wrbVar = osbVar.e;
            return wrbVar != null ? new t5v(wrbVar.a, wrbVar.b, rieVar) : new s5v(rieVar);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final ArrayList I(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(E((wqa) it.next()));
        }
        return arrayList;
    }

    public static final utw J(k92 k92Var) {
        k92Var.getClass();
        if (k92Var instanceof b9x) {
            return utw.ERROR;
        }
        if (Intrinsics.f(k92Var, c9x.b)) {
            return utw.OK;
        }
        if (Intrinsics.f(k92Var, d9x.b)) {
            return utw.UNSET;
        }
        k530.a();
        return null;
    }

    public static String K(String str) {
        return d6e.B("PixelSizeableImageUrl(baseUrl=", str, ")");
    }

    public static final void a(final Function0 function0, final o7l o7lVar, final Function2 function2, final Function2 function3, rwv rwvVar, long j2, long j3, final vd9 vd9Var, rk5 rk5Var, final int i2) {
        int i3;
        wce wceVar;
        final rwv rwvVar2;
        final long j4;
        final long j5;
        int i4;
        rwv rwvVar3;
        long j6;
        long jB;
        gh5 gh5Var = ci5.a;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1967984963);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(gh5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i5 |= 524288;
        }
        if ((12582912 & i2) == 0) {
            i5 |= 4194304;
        }
        if ((100663296 & i2) == 0) {
            i5 |= 33554432;
        }
        if ((805306368 & i2) == 0) {
            i5 |= wceVar2.h(vd9Var) ? 536870912 : 268435456;
        }
        if (wceVar2.t0(i5 & 1, (306783379 & i5) != 306783378)) {
            wceVar2.y0();
            if ((i2 & 1) == 0 || wceVar2.R()) {
                sn6 sn6Var = ((vxv) wceVar2.n(wxv.a)).b;
                long jF = ((t05) wceVar2.n(u05.a)).f();
                i4 = i5 & (-267911169);
                rwvVar3 = sn6Var;
                j6 = jF;
                jB = u05.b(jF, wceVar2);
            } else {
                wceVar2.w0();
                i4 = i5 & (-267911169);
                rwvVar3 = rwvVar;
                j6 = j2;
                jB = j3;
            }
            wceVar2.x();
            int i6 = (2147483646 & i4) >> 3;
            wceVar = wceVar2;
            b(function0, szr.K(-309297447, wceVar2, new d1((byte) 8)), o7lVar, function2, function3, rwvVar3, j6, jB, vd9Var, wceVar, (i4 & 896) | (i4 & 14) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 234881024), 0);
            rwvVar2 = rwvVar3;
            j4 = j6;
            j5 = jB;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            rwvVar2 = rwvVar;
            j4 = j2;
            j5 = j3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: m21
                {
                    gh5 gh5Var2 = ci5.a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    gh5 gh5Var2 = ci5.a;
                    ((Integer) obj2).getClass();
                    nw4.a(function0, o7lVar, function2, function3, rwvVar2, j4, j5, vd9Var, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0130 A[PHI: r1 r4 r7 r8 r10
  0x0130: PHI (r1v28 int) = (r1v14 int), (r1v33 int), (r1v34 int) binds: [B:123:0x0172, B:106:0x012d, B:107:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r4v9 o7l) = (r4v4 o7l), (r4v2 o7l), (r4v2 o7l) binds: [B:123:0x0172, B:106:0x012d, B:107:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r7v10 rwv) = (r7v6 rwv), (r7v3 rwv), (r7v3 rwv) binds: [B:123:0x0172, B:106:0x012d, B:107:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r8v7 long) = (r8v4 long), (r8v3 long), (r8v3 long) binds: [B:123:0x0172, B:106:0x012d, B:107:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r10v7 long) = (r10v4 long), (r10v3 long), (r10v3 long) binds: [B:123:0x0172, B:106:0x012d, B:107:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x013d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:115:0x0152  */
    /* JADX WARN: Code duplicated, block: B:118:0x0158  */
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0171  */
    /* JADX WARN: Code duplicated, block: B:124:0x0174  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0102  */
    public static final void b(final Function0 function0, final gh5 gh5Var, o7l o7lVar, final Function2 function2, final Function2 function3, rwv rwvVar, long j2, long j3, vd9 vd9Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        Function2 function4;
        Function2 function5;
        rwv rwvVar2;
        long jF;
        long jB;
        int i5;
        int i6;
        int i7;
        boolean z;
        final o7l o7lVar3;
        final rwv rwvVar3;
        final long j4;
        final long j5;
        final vd9 vd9Var2;
        f6s f6sVarE;
        int i8;
        int i9;
        vd9 vd9Var3;
        int i10;
        int i11;
        int i12;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1409209698);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                function4 = function2;
                if (wceVar.j(function4)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i4 |= i12;
            } else {
                function4 = function2;
            }
            if ((i2 & 24576) == 0) {
                function5 = function3;
                if (wceVar.j(function5)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i4 |= i11;
            } else {
                function5 = function3;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    rwvVar2 = rwvVar;
                    if (wceVar.h(rwvVar2)) {
                        i10 = 131072;
                    }
                    i4 |= i10;
                } else {
                    rwvVar2 = rwvVar;
                }
                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                i4 |= i10;
            } else {
                rwvVar2 = rwvVar;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    jF = j2;
                    int i14 = wceVar.g(jF) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                    i4 |= i14;
                } else {
                    jF = j2;
                }
                i4 |= i14;
            } else {
                jF = j2;
            }
            if ((12582912 & i2) == 0) {
                if ((i3 & 128) == 0) {
                    jB = j3;
                    int i15 = wceVar.g(jB) ? 8388608 : 4194304;
                    i4 |= i15;
                } else {
                    jB = j3;
                }
                i4 |= i15;
            } else {
                jB = j3;
            }
            i5 = i3 & 256;
            if (i5 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (wceVar.h(vd9Var)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i4 |= i6;
            }
            i7 = i4;
            if ((i4 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                wceVar.y0();
                if ((i2 & 1) != 0 || wceVar.R()) {
                    if (i13 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 32) != 0) {
                        i8 = i7 & (-458753);
                        rwvVar2 = ((vxv) wceVar.n(wxv.a)).b;
                    } else {
                        i8 = i7;
                    }
                    if ((i3 & 64) != 0) {
                        jF = ((t05) wceVar.n(u05.a)).f();
                        i8 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jB = u05.b(jF, wceVar);
                        i9 = i8 & (-29360129);
                    } else {
                        i9 = i8;
                    }
                    if (i5 != 0) {
                        vd9Var3 = new vd9(7);
                    }
                    o7l o7lVar4 = o7lVar2;
                    rwv rwvVar4 = rwvVar2;
                    long j6 = jF;
                    long j7 = jB;
                    wceVar.x();
                    dl5.j(function0, vd9Var3, szr.K(-488319269, wceVar, new yx(gh5Var, o7lVar4, function4, function5, rwvVar4, j6, j7)), wceVar, (i9 & 14) | 384 | (((268435454 & i9) >> 21) & SyslogConstants.LOG_ALERT), 0);
                    vd9Var2 = vd9Var3;
                    o7lVar3 = o7lVar4;
                    rwvVar3 = rwvVar4;
                    j4 = j6;
                    j5 = j7;
                } else {
                    wceVar.w0();
                    i9 = (i3 & 32) != 0 ? i7 & (-458753) : i7;
                    if ((i3 & 64) != 0) {
                        i9 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        i9 &= -29360129;
                    }
                }
                vd9Var3 = vd9Var;
                o7l o7lVar5 = o7lVar2;
                rwv rwvVar5 = rwvVar2;
                long j8 = jF;
                long j9 = jB;
                wceVar.x();
                dl5.j(function0, vd9Var3, szr.K(-488319269, wceVar, new yx(gh5Var, o7lVar5, function4, function5, rwvVar5, j8, j9)), wceVar, (i9 & 14) | 384 | (((268435454 & i9) >> 21) & SyslogConstants.LOG_ALERT), 0);
                vd9Var2 = vd9Var3;
                o7lVar3 = o7lVar5;
                rwvVar3 = rwvVar5;
                j4 = j8;
                j5 = j9;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                rwvVar3 = rwvVar2;
                j4 = jF;
                j5 = jB;
                vd9Var2 = vd9Var;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: n21
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        nw4.b(function0, gh5Var, o7lVar3, function2, function3, rwvVar3, j4, j5, vd9Var2, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        if ((i2 & 3072) == 0) {
            function4 = function2;
            if (wceVar.j(function4)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i4 |= i12;
        } else {
            function4 = function2;
        }
        if ((i2 & 24576) == 0) {
            function5 = function3;
            if (wceVar.j(function5)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i4 |= i11;
        } else {
            function5 = function3;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                rwvVar2 = rwvVar;
                if (wceVar.h(rwvVar2)) {
                    i10 = 131072;
                }
                i4 |= i10;
            } else {
                rwvVar2 = rwvVar;
            }
            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            i4 |= i10;
        } else {
            rwvVar2 = rwvVar;
        }
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                jF = j2;
                if (wceVar.g(jF)) {
                }
                i4 |= i14;
            } else {
                jF = j2;
            }
            i4 |= i14;
        } else {
            jF = j2;
        }
        if ((12582912 & i2) == 0) {
            if ((i3 & 128) == 0) {
                jB = j3;
                if (wceVar.g(jB)) {
                }
                i4 |= i15;
            } else {
                jB = j3;
            }
            i4 |= i15;
        } else {
            jB = j3;
        }
        i5 = i3 & 256;
        if (i5 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (wceVar.h(vd9Var)) {
                i6 = 67108864;
            } else {
                i6 = 33554432;
            }
            i4 |= i6;
        }
        i7 = i4;
        if ((i4 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i7 & 1, z)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    o7lVar2 = l7l.b;
                }
                if ((i3 & 32) != 0) {
                    i8 = i7 & (-458753);
                    rwvVar2 = ((vxv) wceVar.n(wxv.a)).b;
                } else {
                    i8 = i7;
                }
                if ((i3 & 64) != 0) {
                    jF = ((t05) wceVar.n(u05.a)).f();
                    i8 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    jB = u05.b(jF, wceVar);
                    i9 = i8 & (-29360129);
                } else {
                    i9 = i8;
                }
                if (i5 != 0) {
                    vd9Var3 = new vd9(7);
                } else {
                    vd9Var3 = vd9Var;
                }
            } else {
                if (i13 != 0) {
                    o7lVar2 = l7l.b;
                }
                if ((i3 & 32) != 0) {
                    i8 = i7 & (-458753);
                    rwvVar2 = ((vxv) wceVar.n(wxv.a)).b;
                } else {
                    i8 = i7;
                }
                if ((i3 & 64) != 0) {
                    jF = ((t05) wceVar.n(u05.a)).f();
                    i8 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    jB = u05.b(jF, wceVar);
                    i9 = i8 & (-29360129);
                } else {
                    i9 = i8;
                }
                if (i5 != 0) {
                    vd9Var3 = new vd9(7);
                } else {
                    vd9Var3 = vd9Var;
                }
            }
            o7l o7lVar6 = o7lVar2;
            rwv rwvVar6 = rwvVar2;
            long j10 = jF;
            long j11 = jB;
            wceVar.x();
            dl5.j(function0, vd9Var3, szr.K(-488319269, wceVar, new yx(gh5Var, o7lVar6, function4, function5, rwvVar6, j10, j11)), wceVar, (i9 & 14) | 384 | (((268435454 & i9) >> 21) & SyslogConstants.LOG_ALERT), 0);
            vd9Var2 = vd9Var3;
            o7lVar3 = o7lVar6;
            rwvVar3 = rwvVar6;
            j4 = j10;
            j5 = j11;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            rwvVar3 = rwvVar2;
            j4 = jF;
            j5 = jB;
            vd9Var2 = vd9Var;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: n21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    nw4.b(function0, gh5Var, o7lVar3, function2, function3, rwvVar3, j4, j5, vd9Var2, (rk5) obj, iI0, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(mjl mjlVar, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        Function1 function2;
        wce wceVar;
        Object lw1Var;
        fhl fhlVar;
        pk5 pk5Var;
        boolean z;
        boolean z2;
        mjl mjlVar2 = mjlVar;
        vlf vlfVar = vlf.t;
        ajl ajlVar = mjlVar2.a;
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1720268192);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(mjlVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function2 = function1;
            i3 |= wceVar2.j(function2) ? 32 : 16;
        } else {
            function2 = function1;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            String permissionString = ajlVar.a.getPermissionString();
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var2) {
                objO1 = new vf(uhlVar, b2);
                wceVar2.R0(objO1);
            }
            fhl fhlVarL = l3j.L(permissionString, (Function1) objO1, wceVar2, 0);
            hxp hxpVarB = fhlVarL.b();
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.booleanValue();
            int i5 = i4 & 14;
            boolean zH = ((i4 & SyslogConstants.LOG_ALERT) == 32) | (i5 == 4) | wceVar2.h(fhlVarL);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var2) {
                fhlVar = fhlVarL;
                pk5Var = pk5Var2;
                lw1Var = new lw1(function2, mjlVar2, fhlVar, uhlVar, null, (byte) 0);
                mjlVar2 = mjlVar2;
                wceVar2.R0(lw1Var);
            } else {
                pk5Var = pk5Var2;
                fhlVar = fhlVarL;
                lw1Var = objO2;
            }
            isg.l(hxpVarB, bool, ajlVar, (Function2) lw1Var, wceVar2);
            boolean z3 = i5 == 4;
            Object objO3 = wceVar2.o0();
            if (z3 || objO3 == pk5Var) {
                objO3 = b.d(Boolean.TRUE, vlfVar);
                wceVar2.R0(objO3);
            }
            uhl uhlVar2 = (uhl) objO3;
            if (mjlVar2.b && ((Boolean) uhlVar2.getValue()).booleanValue()) {
                wceVar2.F0(-958880726);
                zil zilVar = ajlVar.b;
                if (zilVar == null) {
                    wceVar2.F0(-958880727);
                    z2 = false;
                    wceVar2.w(false);
                    wceVar = wceVar2;
                } else {
                    wceVar2.F0(-958880726);
                    ss4 ss4Var = ss4.i;
                    bpy bpyVar = zilVar.a;
                    bpy bpyVar2 = zilVar.b;
                    bpy bpyVar3 = zilVar.c;
                    boolean zH2 = wceVar2.h(uhlVar2) | wceVar2.h(fhlVar);
                    Object objO4 = wceVar2.o0();
                    if (zH2 || objO4 == pk5Var) {
                        objO4 = new pb(fhlVar, uhlVar2, HttpConstants.CR);
                        wceVar2.R0(objO4);
                    }
                    tb60 tb60Var = new tb60(bpyVar3, (Function0) objO4);
                    bpy bpyVar4 = new bpy(R.string.poi_dialog_deny_cta);
                    boolean zH3 = wceVar2.h(uhlVar2) | ((i4 & 896) == 256);
                    Object objO5 = wceVar2.o0();
                    if (zH3 || objO5 == pk5Var) {
                        z = false;
                        objO5 = new kw1(function0, uhlVar2, (byte) 0);
                        wceVar2.R0(objO5);
                    } else {
                        z = false;
                    }
                    z2 = z;
                    ss4Var.a(bpyVar, tb60Var, new tb60(bpyVar4, (Function0) objO5), null, null, bpyVar2, szr.K(239115608, wceVar2, new r0(zilVar, (byte) 6)), null, null, null, wceVar2, 1572864, 0, 920);
                    wceVar = wceVar2;
                    wceVar.w(z2);
                    Unit unit = Unit.a;
                }
                wceVar.w(z2);
            } else {
                wceVar = wceVar2;
                wceVar.F0(-957827780);
                Unit unit2 = Unit.a;
                boolean zH4 = wceVar.h(fhlVar);
                Object objO6 = wceVar.o0();
                if (zH4 || objO6 == pk5Var) {
                    objO6 = new or(fhlVar, null, (byte) 3);
                    wceVar.R0(objO6);
                }
                isg.k(wceVar, unit2, (Function2) objO6);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) mjlVar2, (Object) function1, (Object) function0, i2, (byte) 10);
        }
    }

    public static final void d(Function2 function2, rk5 rk5Var, int i2) {
        int i3;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-182272942);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(305319388, wceVar, new vx(function2, b2)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a03(function2, i2, b3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x014d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0161  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void e(o7l o7lVar, boolean z, float f2, long j2, long j3, rk5 rk5Var, final int i2, final int i3) {
        o7l o7lVar2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        final float f3;
        final long j4;
        final long j5;
        final o7l o7lVar3;
        final boolean z4;
        f6s f6sVarE;
        l7l l7lVar;
        long jC;
        long jC2;
        vuh vuhVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO0;
        float f4;
        float f5;
        long j6;
        long j7;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2064701958);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            o7lVar2 = o7lVar;
        } else if ((i2 & 6) == 0) {
            o7lVar2 = o7lVar;
            i4 = i2 | (wceVar.h(o7lVar2) ? 4 : 2);
        } else {
            o7lVar2 = o7lVar;
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 48) == 0) {
                z2 = z;
                i4 |= wceVar.i(z2) ? 32 : 16;
            }
            i5 = i4 | 28032;
            if ((i5 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i5 & 1, z3)) {
                l7lVar = l7l.b;
                if (i6 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i7 != 0) {
                    z2 = true;
                }
                long j8 = vz4.d;
                jC = vz4.c(j8, 0.37f);
                jC2 = vz4.c(j8, 0.4f);
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(o7lVar2, x19.d.d(wceVar), bb20.k);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarN);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                if ((i5 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((i5 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z9 = z5 | z6;
                if ((i5 & 57344) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | z9;
                objO0 = wceVar.o0();
                f4 = 24.0f;
                if (!z8 || objO0 == qk5.a) {
                    objO0 = new nk4(f4, jC, jC2, (byte) 0);
                    f5 = 24.0f;
                    j6 = jC;
                    j7 = jC2;
                    wceVar.R0(objO0);
                } else {
                    f5 = 24.0f;
                    j7 = jC2;
                    j6 = jC;
                }
                o41.a(6, wceVar, o7lVarD, (Function1) objO0);
                if (z2) {
                    wceVar.F0(264314229);
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, k4q.a, wceVar, 3120, 4);
                    wceVar.w(false);
                } else {
                    wceVar.F0(264849506);
                    wceVar.w(false);
                }
                wceVar.w(true);
                f3 = f5;
                j4 = j6;
                j5 = j7;
            } else {
                wceVar.w0();
                f3 = f2;
                j4 = j2;
                j5 = j3;
            }
            o7lVar3 = o7lVar2;
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ok4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        nw4.e(o7lVar3, z4, f3, j4, j5, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        z2 = z;
        i5 = i4 | 28032;
        if ((i5 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i5 & 1, z3)) {
            l7lVar = l7l.b;
            if (i6 != 0) {
                o7lVar2 = l7lVar;
            }
            if (i7 != 0) {
                z2 = true;
            }
            long j9 = vz4.d;
            jC = vz4.c(j9, 0.37f);
            jC2 = vz4.c(j9, 0.4f);
            mx8 mx8Var2 = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVar2, x19.d.d(wceVar), bb20.k);
            mok mokVarC2 = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            if ((i5 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((i5 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z10 = z5 | z6;
            if ((i5 & 57344) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z7 | z10;
            objO0 = wceVar.o0();
            f4 = 24.0f;
            if (z8) {
                objO0 = new nk4(f4, jC, jC2, (byte) 0);
                f5 = 24.0f;
                j6 = jC;
                j7 = jC2;
                wceVar.R0(objO0);
            } else {
                objO0 = new nk4(f4, jC, jC2, (byte) 0);
                f5 = 24.0f;
                j6 = jC;
                j7 = jC2;
                wceVar.R0(objO0);
            }
            o41.a(6, wceVar, o7lVarD2, (Function1) objO0);
            if (z2) {
                wceVar.F0(264314229);
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, k4q.a, wceVar, 3120, 4);
                wceVar.w(false);
            } else {
                wceVar.F0(264849506);
                wceVar.w(false);
            }
            wceVar.w(true);
            f3 = f5;
            j4 = j6;
            j5 = j7;
        } else {
            wceVar.w0();
            f3 = f2;
            j4 = j2;
            j5 = j3;
        }
        o7lVar3 = o7lVar2;
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ok4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    nw4.e(o7lVar3, z4, f3, j4, j5, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r14v4, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v0, types: [vlf] */
    /* JADX WARN: Type inference failed for: r5v18, types: [hz8, tfx] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    public static final void f(pd30 pd30Var, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        ?? r14;
        int i4;
        ?? r2;
        l7l l7lVar;
        Function0 function1;
        ?? r3 = vlf.u;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1587179124);
        if ((i2 & 48) == 0) {
            i3 = (wceVar.h(pd30Var) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        int i5 = i2 & 3072;
        l7l l7lVar2 = l7l.b;
        if (i5 == 0) {
            i3 |= wceVar.h(l7lVar2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1169) != 1168)) {
            jy9 jy9Var = al6.f;
            ia3 ia3Var = jy9.p;
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarD, y29.H, y29.G);
            x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            int i6 = i3;
            cpy cpyVar = pd30Var.c;
            yfx yfxVar = pd30Var.b.e;
            if (cpyVar == null) {
                wceVar.F0(343373348);
                wceVar.w(false);
                i4 = i6;
                l7lVar = l7lVar2;
                r2 = 0;
            } else {
                wceVar.F0(343373349);
                i4 = i6;
                r2 = 0;
                l7lVar = l7lVar2;
                r3.I(cpyVar, new e0g(jy9.o), null, yfxVar, uiy.Size300, 0, 0, null, null, null, wceVar, 24576, 0, 996);
                wceVar.w(false);
            }
            tc30 tc30Var = pd30Var.e;
            String str = tc30Var.a;
            String str2 = tc30Var.b;
            yh6 yh6Var = ofj.h;
            o7l o7lVarB = phd.b(1.0f, phw.e(l7lVar, 1.0f), r2);
            int i7 = i4 & 896;
            ?? r9 = i7 == 256 ? 1 : r2;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (r9 != 0 || objO0 == pk5Var) {
                function1 = function0;
                objO0 = new qk(function1, (byte) 7);
                wceVar.R0(objO0);
            } else {
                function1 = function0;
            }
            Function1 function2 = (Function1) objO0;
            ?? r6 = i7 == 256 ? 1 : r2;
            Object objO1 = wceVar.o0();
            if (r6 != 0 || objO1 == pk5Var) {
                objO1 = new qk(function1, (byte) 8);
                wceVar.R0(objO1);
            }
            p45.b(str, str2, o7lVarB, null, null, function2, (Function1) objO1, yh6Var, wceVar, 0, 6, 64120);
            ?? r15 = wceVar;
            cpy cpyVar2 = pd30Var.d;
            if (cpyVar2 == null) {
                r15.F0(344071654);
                r15.w(r2);
            } else {
                r15.F0(344071655);
                rj3.a(yg8.n(phw.e(phw.g(ut3.H0(l7lVar, 0.0f, y29.F, 1), 1.0f), 1.0f), hz8.d.d(r15), bb20.k), r15, r2);
                r3.y(cpyVar2, null, null, yfxVar, riy.Size400, null, null, 0, 0, null, r15, 24576, 0, 998);
                r15.w(r2);
            }
            r15.w(true);
            r14 = r15;
        } else {
            wceVar.w0();
            r14 = wceVar;
        }
        f6s f6sVarE = r14.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(pd30Var, function0, i2);
        }
    }

    public static final void g(rj7 rj7Var, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i2) {
        rj7Var.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1809317745);
        int i3 = i2 | (wceVar.h(rj7Var) ? 4 : 2) | (wceVar.h(lf7Var) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        byte b2 = 0;
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            qj7 qj7Var = rj7Var.c;
            ag7 ag7Var = rj7Var.a;
            jj7 jj7Var = qj7Var instanceof jj7 ? (jj7) qj7Var : null;
            boolean z = jj7Var != null ? jj7Var.a : true;
            String strC = ag7Var.a.c(wceVar, 0);
            String str = ag7Var.b;
            if (str == null) {
                str = "";
            }
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new bj7(lf7Var, b3);
                wceVar.R0(objO0);
            }
            Function2 function2 = (Function2) objO0;
            b3 = i4 != 32 ? (byte) 0 : (byte) 1;
            Object objO1 = wceVar.o0();
            if (b3 != 0 || objO1 == pk5Var) {
                objO1 = new mu7(lf7Var, b2);
                wceVar.R0(objO1);
            }
            u84.i(strC, str, z, function2, (Function0) objO1, o7lVar, false, wceVar, (i3 << 9) & 458752, 64);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(rj7Var, lf7Var, o7lVar, i2, (byte) 7);
        }
    }

    public static final void h(double d2, acb acbVar, double d3, rk5 rk5Var, final int i2) {
        int i3;
        double d4;
        final acb acbVar2;
        final double d5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1783903283);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.d(d2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(acbVar) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            Unit unit = Unit.a;
            boolean z = ((i4 & 14) == 4) | ((i4 & 896) == 256) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                d4 = d2;
                yl9 yl9Var = new yl9(d4, 8.0d, acbVar, null);
                acbVar2 = acbVar;
                wceVar.R0(yl9Var);
                objO0 = yl9Var;
            } else {
                d4 = d2;
                acbVar2 = acbVar;
            }
            isg.k(wceVar, unit, (Function2) objO0);
            d5 = 8.0d;
        } else {
            d4 = d2;
            acbVar2 = acbVar;
            wceVar.w0();
            d5 = d3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final double d6 = d4;
            f6sVarE.d = new Function2() { // from class: xl9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    nw4.h(d6, acbVar2, d5, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(flb flbVar, String str, cpy cpyVar, Function0 function0, boolean z, Function0 function1, boolean z2, Function0 function2, rk5 rk5Var, int i2) {
        int i3;
        flb flbVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-541203394);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(flbVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(cpyVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.i(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.i(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarI = phw.i(phw.e(l7lVar, 1.0f), 40.0f, 0.0f, 2);
            zfx.b.getClass();
            o7l o7lVarC = u2j.C(ut3.H0(o7lVarI, y29.E, 0.0f, 2), "ExploreResultsLoadingHeader", wceVar);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i4 = i3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            riy riyVar = riy.Size200;
            uvh uvhVar = new uvh(1.0f, false);
            boolean z3 = (i4 & 458752) == 131072;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                objO0 = new hua(function1, (byte) 7);
                wceVar.R0(objO0);
            }
            vlfVar.y(apyVar, u2j.C(androidx.compose.foundation.b.c(uvhVar, false, null, null, (Function0) objO0, 15), "number_of_trails", wceVar), null, null, riyVar, null, null, 2, 1, null, wceVar, 113270784, 0, 620);
            wceVar = wceVar;
            if (z2) {
                wceVar.F0(-1863531654);
                ofj ofjVar = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ex8 ex8Var = ex8.i;
                m8g m8gVar = m8g.ExtraSmall;
                String strD0 = uq50.d0(wceVar, R.string.explore_search_results_info_button);
                boolean z4 = (i4 & 29360128) == 8388608;
                Object objO1 = wceVar.o0();
                if (z4 || objO1 == pk5Var) {
                    objO1 = new hua(function2, (byte) 8);
                    wceVar.R0(objO1);
                }
                ofjVar.o(ex8Var, strD0, u2j.C(androidx.compose.foundation.b.c(l7lVar, false, null, null, (Function0) objO1, 15), "results_info_icon", wceVar), m8gVar, null, wceVar, 3072, 16);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(-1863087238);
                wceVar.w(false);
            }
            wceVar.w(true);
            flbVar2 = flbVar;
            l3j.t(cpyVar, function0, fk3Var.a(l7lVar, jy9.h), z, flbVar2 == flb.SortLoading, wceVar, ((i4 >> 6) & 126) | ((i4 >> 3) & 7168));
            wceVar.w(true);
        } else {
            flbVar2 = flbVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i9((Object) flbVar2, (Object) str, cpyVar, (b4e) function0, z, (Object) function1, z2, (Object) function2, i2, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v15 */
    public static final void j(flb flbVar, String str, cpy cpyVar, final deb debVar, Function0 function0, Function0 function1, boolean z, Function1 function2, Function1 function3, Function1 function4, final Function1 function5, final Function1 function6, Function0 function7, boolean z2, Function0 function8, rk5 rk5Var, int i2) {
        ?? r6;
        Object obj;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1840341617);
        int i3 = i2 | (wceVar.f(flbVar.ordinal()) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(cpyVar) ? 256 : 128) | (wceVar.h(debVar) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function2) ? 8388608 : 4194304) | (wceVar.j(function3) ? 67108864 : 33554432) | (wceVar.j(function4) ? 536870912 : 268435456);
        int i4 = (wceVar.j(function5) ? 4 : 2) | (wceVar.j(function6) ? 32 : 16) | (wceVar.j(function7) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.j(function8) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            byte b2 = 6;
            if (debVar == null) {
                wceVar.F0(-989544449);
                wceVar.w(false);
                Unit unit = Unit.a;
            } else if (debVar instanceof ceb) {
                wceVar.F0(-989576565);
                int i5 = i3 & 7168;
                boolean z3 = ((i4 & 14) == 4) | (i5 == 2048);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                Object obj2 = objO0;
                if (z3 || objO0 == pk5Var) {
                    final byte b3 = 1;
                    Function0 function9 = new Function0() { // from class: plb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (b3) {
                                case 0:
                                    function5.invoke(((ceb) debVar).a);
                                    break;
                                default:
                                    function5.invoke(((ceb) debVar).a);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function9);
                    obj2 = function9;
                }
                Function0 function10 = (Function0) obj2;
                float fFloatValue = ((Number) function0.invoke()).floatValue();
                o7l o7lVarZ = ln1.Z(vbh.S(hzg.j(l7lVar), new z24(fFloatValue, b2)), new x48(fFloatValue, (byte) 11));
                zfx.b.getClass();
                o7l o7lVarG0 = ut3.G0(o7lVarZ, y29.E, y29.C);
                ft00 ft00Var = ((ceb) debVar).a;
                boolean z4 = (i5 == 2048) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
                Object objO1 = wceVar.o0();
                if (z4 || objO1 == pk5Var) {
                    r6 = 0;
                    final boolean z5 = false ? 1 : 0;
                    Function0 function11 = new Function0() { // from class: plb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (z5) {
                                case 0:
                                    function6.invoke(((ceb) debVar).a);
                                    break;
                                default:
                                    function6.invoke(((ceb) debVar).a);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function11);
                    obj = function11;
                } else {
                    r6 = 0;
                    obj = objO1;
                }
                r9j.C(r6, wceVar, oy2.C(o7lVarG0, ft00Var, (Function0) obj), function10);
                wceVar.w(r6);
                Unit unit2 = Unit.a;
            } else {
                if (!(debVar instanceof beb)) {
                    throw yjx.p(wceVar, -989578353, false);
                }
                wceVar.F0(-989558114);
                q4s q4sVar = ((beb) debVar).a;
                apy apyVar = q4sVar.a;
                tfg tfgVar = q4sVar.b;
                float fFloatValue2 = ((Number) function0.invoke()).floatValue();
                zti.u(apyVar, tfgVar, function2, function3, function4, ln1.Z(vbh.S(hzg.j(l7lVar), new z24(fFloatValue2, (byte) 6)), new x48(fFloatValue2, (byte) 11)), wceVar, (i3 >> 15) & 65408);
                wceVar.w(false);
                Unit unit3 = Unit.a;
            }
            int i6 = i3 & 1022;
            int i7 = i3 >> 6;
            int i8 = (i7 & 57344) | i6 | (i7 & 7168);
            int i9 = i4 << 9;
            i(flbVar, str, cpyVar, function1, z, function7, z2, function8, wceVar, i8 | (458752 & i9) | (3670016 & i9) | (i9 & 29360128));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lkb(flbVar, str, cpyVar, debVar, function0, function1, z, function2, function3, function4, function5, function6, function7, z2, function8, i2);
        }
    }

    public static final void k(Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1349534768);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarK = a930.k(l7l.b, 0.95f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarG0 = ut3.G0(androidx.compose.foundation.b.c(yg8.n(o7lVarK, py8.d.d(wceVar), pwt.a), false, null, null, function0, 15), 16.0f, 10.0f);
            idu iduVarA = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            ofj ofjVar = ofj.p;
            l8g l8gVar = new l8g(R.drawable.cell_signal_none);
            l29 l29Var = l29.d;
            ofjVar.g(l8gVar, null, null, null, l29Var, wceVar, 48, 12);
            ofjVar.g(new l8g(R.drawable.ic_message_bubble), "Give bandwidth feedback", null, null, l29Var, wceVar, 48, 12);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i2, b2);
        }
    }

    public static final void l(Function0 function0, final float f2, final long j2, rk5 rk5Var, final int i2) {
        final Function0 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(266441023);
        int i3 = i2 | 1462;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new bwc((byte) 15);
                    wceVar.R0(objO0);
                }
                function0 = (Function0) objO0;
                mx8 mx8Var = zfx.a;
                j2 = a09.d.d(wceVar);
                f2 = 48.0f;
            } else {
                wceVar.w0();
            }
            Function0 function2 = function0;
            wceVar.x();
            dl5.j(function2, null, szr.K(-1726860266, wceVar, new Function2() { // from class: t2e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Window window;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ViewParent parent = ((View) wceVar2.n(AndroidCompositionLocals_androidKt.f)).getParent();
                        nd9 nd9Var = parent instanceof nd9 ? (nd9) parent : null;
                        if (nd9Var != null && (window = nd9Var.k) != null) {
                            window.setDimAmount(0.0f);
                        }
                        mgr.b(phw.n(l7l.b, f2), j2, 0.0f, 0L, 0, wceVar2, 0, 28);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 390, 2);
            function1 = function2;
        } else {
            wceVar.w0();
            function1 = function0;
        }
        final float f3 = f2;
        final long j3 = j2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(f3, j3, i2) { // from class: u2e
                public final /* synthetic */ float c;
                public final /* synthetic */ long d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    nw4.l(this.b, this.c, this.d, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void m(x8g x8gVar, String str, bpy bpyVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1936211700);
        int i3 = i2 | (wceVar.h(x8gVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(bpyVar) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            ofj.p.o(x8gVar, null, null, m8g.Medium, null, wceVar, (i3 & 14) | 3120, 20);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            wceVar = wceVar;
            vlfVar.C(dpy.f(str), tiy.Size200, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            tiy tiyVar = tiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.C(bpyVar, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar, ((i3 >> 6) & 14) | 48, 0, 988);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) x8gVar, (Object) str, (Object) bpyVar, (Object) o7lVar2, i2, (byte) 24);
        }
    }

    public static final void n(boolean z, z2f z2fVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        z2fVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-722485088);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(z2fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            yg8.b(((i3 >> 3) & SyslogConstants.LOG_ALERT) | i4, 0, wceVar, function0, z);
            c5q.e(z, null, 0.0f, true, function0, function0, szr.K(-1339121196, wceVar, new ydc((Object) z2fVar, (Object) function0, (byte) 11)), wceVar, i4 | 1575936 | (57344 & (i3 << 6)) | ((i3 << 9) & 458752), 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf(z, (Object) z2fVar, (Object) function0, i2, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x022c  */
    public static final void o(z2f z2fVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        long jG;
        boolean z;
        String str;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1615329204);
        int i3 = i2 | (wceVar.h(z2fVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.c(SystemClock.elapsedRealtimeNanos());
                wceVar.R0(objO0);
            }
            jqw jqwVar = (jqw) objO0;
            Long l2 = z2fVar.d;
            Double d2 = z2fVar.c;
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (objO1 == pk5Var) {
                objO1 = new h2f(jqwVar, continuation, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, l2, (Function2) objO1);
            boolean zG = wceVar.g(jqwVar.g());
            Object objO2 = wceVar.o0();
            if (zG || objO2 == pk5Var) {
                if (l2 != null) {
                    jG = jqwVar.g() - l2.longValue();
                } else {
                    jG = -1;
                }
                objO2 = Long.valueOf(jG);
                wceVar.R0(objO2);
            }
            long jLongValue = ((Number) objO2).longValue();
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarG0 = ut3.G0(o7lVarE, f2, f2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            vlfVar.y(new bpy(R.string.navigator_gps_sheet_title), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            float f3 = y29.E;
            bpy bpyVarG = jwo.g(l7lVar, f3, wceVar, R.string.navigator_gps_sheet_body);
            tiy tiyVar = tiy.Size200;
            o29 o29Var = o29.d;
            vlfVar.C(bpyVarG, tiyVar, null, null, null, o29Var, 0, 0, null, wceVar, 48, 0, 988);
            vlfVar.I(jwo.g(l7lVar, f2, wceVar, R.string.navigator_gps_sheet_section), null, null, o29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, phw.g(l7lVar, y29.D));
            mx8 mx8Var = mx8.a;
            gx8 gx8Var = gx8.o;
            String strC0 = "—";
            if (d2 == null || d2.doubleValue() <= 0.0d || 1 > jLongValue || jLongValue >= 90000000000L) {
                z = false;
                wceVar.F0(2109520369);
                wceVar.w(false);
                str = "—";
            } else {
                wceVar.F0(2109294658);
                z = false;
                Serializable serializableH = chj.H(z2fVar.e ? new n3l(d2.doubleValue()) : new lqc(n3l.h(d2.doubleValue())), (Context) wceVar.n(AndroidCompositionLocals_androidKt.b), 0);
                ect ectVar = gct.c;
                if (serializableH instanceof fct) {
                    serializableH = null;
                }
                String str2 = (String) serializableH;
                if (str2 == null) {
                    str2 = "—";
                }
                wceVar.w(false);
                str = str2;
            }
            m(gx8Var, str, new bpy(R.string.navigator_gps_sheet_accuracy_label), null, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar, f3));
            hx8 hx8Var = hx8.m;
            long jG2 = jqwVar.g();
            if (l2 != null) {
                if (l2.longValue() > 0) {
                    wceVar.F0(1355861578);
                    long jLongValue2 = (jG2 - l2.longValue()) / 1000000000;
                    strC0 = uq50.c0(R.string.navigator_gps_sheet_last_checked_value, new Object[]{Long.valueOf(jLongValue2 >= 0 ? jLongValue2 : 0L)}, wceVar);
                    wceVar.w(z);
                } else {
                    wceVar.F0(1356064225);
                    wceVar.w(z);
                }
            } else {
                wceVar.F0(1356064225);
                wceVar.w(z);
            }
            m(hx8Var, strC0, new bpy(R.string.navigator_gps_sheet_last_checked_label), null, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9.r.E(new bpy(R.string.navigator_gps_sheet_dismiss), new bpy(R.string.navigator_gps_sheet_dismiss), function0, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i3 << 3) & 896) | 3072, 4080);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g2f(z2fVar, function0, o7lVar2, i2, (byte) 0);
        }
    }

    public static final String q(int i2, int i3, String str) {
        str.getClass();
        return new oeg(str, "", new xdg(i2, i3), null, null, false, null, false, false, null, null, null, null, null, null, 65528).p;
    }

    public static final e1s r(ycd ycdVar, mr4 mr4Var) {
        ycdVar.getClass();
        Continuation continuation = null;
        byte b2 = 1;
        ycd ycdVarR = pgj.R(new gdd(ycdVar, new v8(continuation, (Object) mr4Var, (byte) 10), continuation, b2));
        int i2 = 3;
        a21 a21Var = new a21(i2, continuation);
        ycdVarR.getClass();
        byte b3 = 0;
        byte b4 = 2;
        return oo3.T(new xdd(new ced(new tr(new cgu(new gdd(ycdVarR, a21Var, continuation, b3)), b4), new x91(b4, continuation, b2)), new bv3(i2, continuation, b3), b3), mr4Var, i5w.b);
    }

    public static final int s(View view, int i2) {
        int i3 = 0;
        int i4 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i2);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i4 = i3;
            }
            i3++;
            Object objC0 = gfj.c0(view);
            view = objC0 instanceof View ? (View) objC0 : null;
        }
        return i4;
    }

    public static final View t(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(s(view, R.id.view_tree_lifecycle_owner), s(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i2 = 0;
        View view3 = view2;
        while (view != null) {
            if (i2 == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (v(view) == null) {
                i2++;
                Object objC0 = gfj.c0(view);
                View view4 = view2;
                view2 = view;
                view = objC0 instanceof View ? (View) objC0 : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Serializable u(String str) {
        try {
            ect ectVar = gct.c;
            switch (str.hashCode()) {
                case -1256037238:
                    if (str.equals("urn:alltrails:collaboration:alerts:invitation-expired")) {
                        return ay.INVITATION_EXPIRED;
                    }
                    break;
                case -969507814:
                    if (str.equals("urn:alltrails:collaboration:alerts:items-removed")) {
                        return ay.ITEMS_REMOVED;
                    }
                    break;
                case -100940445:
                    if (str.equals("urn:alltrails:collaboration:alerts:full-list")) {
                        return ay.FULL_LIST;
                    }
                    break;
                case -26773470:
                    if (str.equals("urn:alltrails:collaboration:alerts:ownership-transfer")) {
                        return ay.OWNERSHIP_TRANSFER;
                    }
                    break;
                case 1422995554:
                    if (str.equals("urn:alltrails:collaboration:alerts:joined")) {
                        return ay.JOINED;
                    }
                    break;
            }
            throw new IllegalStateException("Unexpected alert type: ".concat(str).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final mk5 v(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (mk5) weakReference.get();
        }
        return null;
    }

    public static int w(int i2) {
        if (i2 == -1) {
            return -1;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 34) {
            switch (i2) {
                case 21:
                case 23:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    i2 = 6;
                    break;
                case 22:
                case 24:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    i2 = 4;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    i2 = 0;
                    break;
            }
        }
        if (i3 >= 30) {
            return i2;
        }
        if (i2 != 12) {
            if (i2 == 13) {
                return 6;
            }
            if (i2 != 16) {
                if (i2 != 17) {
                    return i2;
                }
                return 0;
            }
        }
        return 1;
    }

    public static final String x(rn rnVar) {
        rnVar.getClass();
        if (rnVar != null) {
            if (rnVar instanceof pn) {
                return ((pn) rnVar).c;
            }
            if (rnVar instanceof qn) {
                return ((qn) rnVar).b.toURI().toString();
            }
            if ((rnVar instanceof on) || (rnVar instanceof nn)) {
                return null;
            }
        }
        k530.a();
        return null;
    }

    public static skd y() {
        skd skdVar;
        skd skdVar2 = t;
        if (skdVar2 != null) {
            return skdVar2;
        }
        Object obj = null;
        try {
            skdVar = new skd(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), (byte) 19);
        } catch (NoSuchMethodException unused) {
            skdVar = new skd(obj, obj, obj, obj, (byte) 19);
        }
        t = skdVar;
        return skdVar;
    }

    public static Boolean z(Class cls) throws IllegalAccessException, InvocationTargetException {
        cls.getClass();
        Method method = (Method) y().b;
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(cls, null);
        objInvoke.getClass();
        return (Boolean) objInvoke;
    }
}
