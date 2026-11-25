package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.shared.tooltips.domain.Tooltip;
import io.netty.handler.codec.http.HttpConstants;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7x extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7x(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                h7x h7xVar = new h7x(obj2, continuation, (byte) 0);
                h7xVar.i = obj;
                return h7xVar;
            case 1:
                return new h7x((mex) this.i, (Function0) obj2, continuation, (byte) 1);
            case 2:
                h7x h7xVar2 = new h7x(obj2, continuation, (byte) 2);
                h7xVar2.i = obj;
                return h7xVar2;
            case 3:
                return new h7x((j2t) this.i, (nmx) obj2, continuation, (byte) 3);
            case 4:
                h7x h7xVar3 = new h7x(obj2, continuation, (byte) 4);
                h7xVar3.i = obj;
                return h7xVar3;
            case 5:
                return new h7x((jk8) this.i, (hrx) obj2, continuation, (byte) 5);
            case 6:
                return new h7x((bzw) this.i, (c9j) obj2, continuation, (byte) 6);
            case 7:
                return new h7x((ddy) this.i, (fhm) obj2, continuation, (byte) 7);
            case 8:
                return new h7x((String) this.i, (uhl) obj2, continuation, (byte) 8);
            case 9:
                return new h7x((q5z) this.i, (Tooltip) obj2, continuation, (byte) 9);
            case 10:
                h7x h7xVar4 = new h7x(obj2, continuation, (byte) 10);
                h7xVar4.i = obj;
                return h7xVar4;
            case 11:
                return new h7x((pcz) this.i, (lbz) obj2, continuation, (byte) 11);
            case 12:
                return new h7x((sez) this.i, (d7s) obj2, continuation, (byte) 12);
            case 13:
                h7x h7xVar5 = new h7x(continuation, (TrailDetailsActivity) obj2, HttpConstants.CR);
                h7xVar5.i = obj;
                return h7xVar5;
            case 14:
                return new h7x((TrailDetailsFragment) this.i, (oqz) obj2, continuation, (byte) 14);
            case 15:
                h7x h7xVar6 = new h7x(continuation, obj2, (byte) 15);
                h7xVar6.i = obj;
                return h7xVar6;
            case 16:
                return new h7x((uhl) this.i, (h000) obj2, continuation, (byte) 16);
            case 17:
                h7x h7xVar7 = new h7x(obj2, continuation, (byte) 17);
                h7xVar7.i = obj;
                return h7xVar7;
            case 18:
                h7x h7xVar8 = new h7x(obj2, continuation, (byte) 18);
                h7xVar8.i = obj;
                return h7xVar8;
            case 19:
                return new h7x((n500) this.i, (b200) obj2, continuation, (byte) 19);
            case 20:
                h7x h7xVar9 = new h7x(obj2, continuation, (byte) 20);
                h7xVar9.i = obj;
                return h7xVar9;
            case 21:
                return new h7x((l9z) this.i, (uhl) obj2, continuation, (byte) 21);
            case 22:
                return new h7x((s9z) this.i, (hqw) obj2, continuation, (byte) 22);
            case 23:
                h7x h7xVar10 = new h7x(obj2, continuation, (byte) 23);
                h7xVar10.i = obj;
                return h7xVar10;
            case 24:
                h7x h7xVar11 = new h7x(obj2, continuation, (byte) 24);
                h7xVar11.i = obj;
                return h7xVar11;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                h7x h7xVar12 = new h7x(obj2, continuation, (byte) 25);
                h7xVar12.i = obj;
                return h7xVar12;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                h7x h7xVar13 = new h7x(obj2, continuation, (byte) 26);
                h7xVar13.i = obj;
                return h7xVar13;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                h7x h7xVar14 = new h7x(obj2, continuation, (byte) 27);
                h7xVar14.i = obj;
                return h7xVar14;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                h7x h7xVar15 = new h7x(obj2, continuation, (byte) 28);
                h7xVar15.i = obj;
                return h7xVar15;
            default:
                return new h7x((els) this.i, (dls) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((h7x) create((j7x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((h7x) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((h7x) create((t60) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((h7x) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((h7x) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((h7x) create((b300) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((h7x) create((o500) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((h7x) create((pyi) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((h7x) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((h7x) create((vh00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((h7x) create((jm00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((h7x) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((h7x) create((Set) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((h7x) create((h110) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((h7x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:203:0x05be  */
    /* JADX WARN: Code duplicated, block: B:211:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:257:0x06e4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        i7x i7xVar;
        qf1 mf1Var;
        qf1 jf1Var;
        x89 x89Var;
        String strSubstring;
        Object value;
        enl enlVar;
        Object value2;
        xh00 xh00Var;
        Object value3;
        Object value4;
        n03 key;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        Object value10;
        byte b = this.h;
        String str = "";
        byte b2 = 1;
        byte b3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                j7x j7xVar = (j7x) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                n7x n7xVar = (n7x) obj2;
                n030 n030Var = n7xVar.c;
                r60 r60Var = j7xVar.b;
                String str2 = j7xVar.f;
                l80 l80Var = j7xVar.a;
                String str3 = r60Var != null ? r60Var.a : null;
                if (str3 == null) {
                    i7xVar = null;
                } else {
                    int iHashCode = str3.hashCode();
                    if (iHashCode != 76) {
                        if (iHashCode != 79) {
                            if (iHashCode == 80 && str3.equals("P")) {
                                i7xVar = i7x.PointToPoint;
                            } else {
                                i7xVar = null;
                            }
                        } else if (str3.equals("O")) {
                            i7xVar = i7x.OutAndBack;
                        } else {
                            i7xVar = null;
                        }
                    } else if (str3.equals("L")) {
                        i7xVar = i7x.Loop;
                    } else {
                        i7xVar = null;
                    }
                }
                bpy bpyVar = i7xVar != null ? new bpy(i7xVar.getLabelId()) : null;
                e6x e6xVar = n7xVar.e;
                ArrayList arrayList = new ArrayList();
                Double d = new Double(l80Var.a);
                w89 w89Var = w89.Length;
                bpy bpyVar2 = new bpy(R.string.stats_trail_length_label);
                double dDoubleValue = d.doubleValue();
                boolean z = n030Var.k() == vok.Metric;
                String strB = z ? ec10.b(n3l.i(dDoubleValue)) : ec10.b(n3l.j(dDoubleValue));
                if (z) {
                    strB.getClass();
                    mf1Var = new kf1(strB);
                } else {
                    strB.getClass();
                    mf1Var = new mf1(strB);
                }
                arrayList.add(new x89(w89Var, bpyVar2, new s89(mf1Var)));
                Double d2 = new Double(l80Var.b.b);
                w89 w89Var2 = w89.ElevationGain;
                bpy bpyVar3 = new bpy(R.string.stats_elevation_gain_label);
                double dDoubleValue2 = d2.doubleValue();
                boolean z2 = n030Var.k() == vok.Metric;
                String strC = z2 ? ec10.c(dDoubleValue2) : ec10.c(n3l.h(dDoubleValue2));
                if (z2) {
                    strC.getClass();
                    jf1Var = new lf1(strC);
                } else {
                    strC.getClass();
                    jf1Var = new jf1(strC);
                }
                arrayList.add(new x89(w89Var2, bpyVar3, new s89(jf1Var)));
                j80 j80Var = l80Var.d;
                if (j80Var != null) {
                    w89 w89Var3 = w89.TimeToComplete;
                    bpy bpyVar4 = new bpy(R.string.estimated_time_label_short);
                    vua vuaVar = n7xVar.d;
                    String str4 = j80Var.a;
                    vuaVar.getClass();
                    String strA = vua.a(str4, true);
                    String str5 = j80Var.b;
                    int length = str5.length() - 1;
                    while (true) {
                        if (-1 >= length) {
                            strSubstring = "";
                        } else if (str5.charAt(length) == '+') {
                            length--;
                        } else {
                            strSubstring = str5.substring(0, length + 1);
                        }
                    }
                    x89Var = new x89(w89Var3, bpyVar4, new s89(new hf1(strA, strSubstring)));
                } else {
                    x89Var = null;
                }
                if (x89Var != null) {
                    arrayList.add(x89Var);
                }
                Integer num = i7xVar != null ? new Integer(i7xVar.getIconId()) : null;
                x89 x89Var2 = (num == null || bpyVar == null) ? null : new x89(w89.RouteType, bpyVar, new t89(new w8g(num.intValue())));
                if (x89Var2 != null) {
                    arrayList.add(x89Var2);
                }
                i99 i99Var = new i99(isg.c0(arrayList));
                String str6 = j7xVar.c;
                String str7 = j7xVar.d;
                String str8 = j7xVar.e;
                if (StringsKt.T(str2)) {
                    String str9 = str8 == null ? null : str8;
                    if (str9 == null || StringsKt.T(str9)) {
                        String str10 = str7 == null ? null : str7;
                        if (str10 == null || StringsKt.T(str10)) {
                            String str11 = str6 == null ? null : str6;
                            if (str11 != null && !StringsKt.T(str11)) {
                                str = str6;
                            }
                        } else {
                            str = str7;
                        }
                    } else {
                        str = str8;
                    }
                } else {
                    str = str2;
                }
                p7x p7xVar = new p7x(str, i99Var);
                e6xVar.getClass();
                e6xVar.m(null, p7xVar);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((mex) this.i).b == null) {
                    ((Function0) obj2).invoke();
                }
                return Unit.a;
            case 2:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cjx cjxVar = (cjx) obj2;
                int i = cjx.f;
                ghlVar.d((d0r) cjxVar.c.getValue());
                ghlVar.d((d0r) cjxVar.d.getValue());
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                j2t j2tVar = (j2t) this.i;
                nmx nmxVar = (nmx) obj2;
                if (j2tVar != null) {
                    nmxVar.getClass();
                    if (!nmxVar.r) {
                        nmxVar.r = true;
                        nmxVar.J6(new kec(new j7b(j2tVar)));
                    }
                } else {
                    nmx.L6(nmxVar, false, false, 3);
                }
                return Unit.a;
            case 4:
                to6 to6Var = (to6) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hpx hpxVar = (hpx) obj2;
                ln1.f0(to6Var, null, null, new dpx(hpxVar, objArr2 == true ? 1 : 0, b3), 3);
                ln1.f0(to6Var, null, null, new dpx(hpxVar, objArr == true ? 1 : 0, b2), 3);
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((jk8) this.i).a()) {
                    hrx hrxVar = (hrx) obj2;
                    hrxVar.h.p(a930.G(hrxVar));
                    mr4 mr4VarG = a930.G(hrxVar);
                    f2w f2wVar = hrxVar.c;
                    f2wVar.getClass();
                    ln1.f0(mr4VarG, null, null, new mtv(f2wVar, objArr8 == true ? 1 : 0, (byte) 25), 3);
                    mr4 mr4VarG2 = a930.G(hrxVar);
                    f2w f2wVar2 = hrxVar.d;
                    m7h m7hVarF0 = (m7h) f2wVar2.g;
                    if (m7hVarF0 == null) {
                        m7hVarF0 = ln1.f0(mr4VarG2, null, null, new lqx(f2wVar2, objArr3 == true ? 1 : 0, b3), 3);
                    } else {
                        if (!m7hVarF0.isActive()) {
                            m7hVarF0 = null;
                        }
                        if (m7hVarF0 == null) {
                            m7hVarF0 = ln1.f0(mr4VarG2, null, null, new lqx(f2wVar2, objArr3 == true ? 1 : 0, b3), 3);
                        }
                    }
                    f2wVar2.g = m7hVarF0;
                    ln1.f0(mr4VarG2, null, null, new lqx(f2wVar2, objArr7 == true ? 1 : 0, b2), 3);
                    mr4 mr4VarG3 = a930.G(hrxVar);
                    k3l k3lVar = hrxVar.e;
                    m7h m7hVarF1 = (m7h) k3lVar.h;
                    if (m7hVarF1 == null) {
                        m7hVarF1 = ln1.f0(mr4VarG3, null, null, new bqx(k3lVar, objArr4 == true ? 1 : 0, b3), 3);
                    } else {
                        if (!m7hVarF1.isActive()) {
                            m7hVarF1 = null;
                        }
                        if (m7hVarF1 == null) {
                            m7hVarF1 = ln1.f0(mr4VarG3, null, null, new bqx(k3lVar, objArr4 == true ? 1 : 0, b3), 3);
                        }
                    }
                    k3lVar.h = m7hVarF1;
                    ln1.f0(mr4VarG3, null, null, new mtv(k3lVar, objArr6 == true ? 1 : 0, (byte) 24), 3);
                    ln1.f0(mr4VarG3, null, null, new bqx(k3lVar, objArr5 == true ? 1 : 0, b2), 3);
                    hrxVar.f.K(a930.G(hrxVar));
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((bzw) this.i).d((c6j) ((c9j) obj2).e);
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ddy ddyVar = (ddy) this.i;
                dcy dcyVar = (dcy) ((fhm) obj2);
                ddyVar.A = null;
                ddyVar.B = null;
                mr4 mr4Var = ddyVar.y;
                if (mr4Var != null) {
                    y1x y1xVar = ddyVar.z;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                        ddyVar.C.invoke(new h3u(null));
                    }
                    ddyVar.z = ln1.f0(mr4Var, ddyVar.m, null, new zcy(ddyVar, dcyVar, mr4Var, null), 2);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uhl uhlVar = (uhl) obj2;
                String str12 = ((vly) uhlVar.getValue()).a.c;
                String str13 = (String) this.i;
                if (!Intrinsics.f(str12, str13)) {
                    vly vlyVar = (vly) uhlVar.getValue();
                    long j = ((vly) uhlVar.getValue()).b;
                    int i2 = tny.c;
                    uhlVar.setValue(vly.b(vlyVar, str13, uny.a(Math.min((int) (j >> 32), str13.length()), Math.min((int) (((vly) uhlVar.getValue()).b & 4294967295L), str13.length())), 4));
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q5z q5zVar = (q5z) this.i;
                Tooltip tooltip = (Tooltip) obj2;
                tfj.i(q5zVar.g.a(), "TooltipViewModel-" + q5zVar.h, "Requesting specific tooltip: " + tooltip, null, 12);
                e6x e6xVar2 = q5zVar.l;
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, tooltip));
                return Unit.a;
            case 10:
                t60 t60Var = (t60) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar3 = ((c6z) obj2).d;
                k6z k6zVar = (k6z) e6xVar3.getValue();
                w60 w60Var = t60Var.d;
                String str14 = w60Var.d;
                if (str14.length() <= 0) {
                    str14 = null;
                }
                e6z e6zVar = str14 != null ? new e6z(str14) : null;
                String str15 = w60Var.c;
                if (str15.length() <= 0) {
                    str15 = null;
                }
                f6z f6zVar = str15 != null ? new f6z(str15) : null;
                String str16 = w60Var.b;
                if (str16.length() <= 0) {
                    str16 = null;
                }
                g6z g6zVar = str16 != null ? new g6z(str16) : null;
                String str17 = w60Var.e;
                if (str17.length() <= 0) {
                    str17 = null;
                }
                i6z i6zVar = str17 != null ? new i6z(str17) : null;
                String str18 = w60Var.g;
                if (str18.length() <= 0) {
                    str18 = null;
                }
                tfg tfgVarC0 = isg.c0(w52.v(new j6z[]{e6zVar, f6zVar, g6zVar, i6zVar, str18 != null ? new d6z(str18) : null}));
                k6zVar.getClass();
                k6z k6zVar2 = new k6z(tfgVarC0);
                e6xVar3.getClass();
                e6xVar3.m(null, k6zVar2);
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Long(((v78) ((pcz) this.i).c).w.I((lbz) obj2));
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                sez sezVar = (sez) this.i;
                cf20 cf20Var = (cf20) sezVar.i.get();
                bf20 bf20Var = ((d7s) obj2).f;
                cf20Var.getClass();
                bf20Var.getClass();
                tfj.i(cf20Var.h.a(), "VerifiedMapFeatureMapController", "setVerifiedMap (from polyline)", null, 12);
                cf20Var.m = bf20Var;
                sezVar.t.l(a.c(cf20Var), null);
                return Unit.a;
            case 13:
                Object obj3 = this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xi9) obj3).a((TrailDetailsActivity) obj2);
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qpz qpzVar = (qpz) ((oqz) obj2);
                TrailDetailsFragment.S0((TrailDetailsFragment) this.i, qpzVar.b, qpzVar.a, null, 4);
                return Unit.a;
            case 15:
                Object obj4 = this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((w7f) obj2).k((List) obj4, true);
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nml nmlVar = (nml) ((uhl) this.i).getValue();
                if (nmlVar != null && (enlVar = nmlVar.c) != null) {
                    h000 h000Var = (h000) obj2;
                    ukf ukfVar = h000Var.b;
                    ist istVar = h000Var.l;
                    sb60 sb60Var = istVar.e;
                    String str19 = (String) enlVar.c.e;
                    if (Intrinsics.f(str19, "trail_filter/{trailId}")) {
                        ukfVar.m.l(nkf.ReviewsFilterScreen);
                    } else if (Intrinsics.f(str19, "trail_details")) {
                        ukfVar.m.l(nkf.TrailDetailsPage);
                        istVar.B6();
                        List list = (List) istVar.k.getValue();
                        sb60Var.getClass();
                        list.getClass();
                        ((e6x) sb60Var.g).m(null, list);
                        ((e6x) sb60Var.e).l(((g1s) sb60Var.d).b.getValue());
                        ((e6x) sb60Var.c).m(null, "");
                        ((e6x) sb60Var.e).l(((g1s) sb60Var.d).b.getValue());
                    } else if (Intrinsics.f(str19, "trail_reviews/{trailId}") || Intrinsics.f(str19, "recent_reviews")) {
                        ukfVar.m.l(nkf.ReviewSearchResults);
                    }
                }
                return Unit.a;
            case 17:
                b300 b300Var = (b300) this.i;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((w200) obj2).g.l(b300Var);
                return Unit.a;
            case 18:
                o500 o500Var = (o500) this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((n500) obj2).J.l(o500Var);
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar4 = ((n500) this.i).J;
                o500 o500Var2 = (o500) e6xVar4.getValue();
                b200 b200Var = (b200) obj2;
                cpy cpyVar = b200Var.a;
                x8g x8gVar = b200Var.b;
                e9g e9gVar = b200Var.c;
                boolean z3 = b200Var.d;
                b200 b200Var2 = b200.f;
                cpyVar.getClass();
                x8gVar.getClass();
                e9gVar.getClass();
                o500 o500VarA = o500.a(o500Var2, new b200(cpyVar, x8gVar, e9gVar, z3, 0.0f), false, false, false, 16382);
                e6xVar4.getClass();
                e6xVar4.m(null, o500VarA);
                return Unit.a;
            case 20:
                pyi pyiVar = (pyi) this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar5 = ((s600) obj2).f;
                do {
                    value2 = e6xVar5.getValue();
                } while (!e6xVar5.k(value2, t600.a((t600) value2, null, null, null, null, null, null, (zi00) pyiVar.b(), null, 191)));
                return Unit.a;
            case 21:
                uhl uhlVar2 = (uhl) obj2;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((l9z) this.i).c.c && !((Boolean) uhlVar2.getValue()).booleanValue()) {
                    uhlVar2.setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((hqw) obj2).h(((l9z) ((s9z) this.i)).b);
                return Unit.a;
            case 23:
                String str20 = (String) this.i;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                str20.getClass();
                w7e w7eVar = new w7e(d6e.B("gallery_highlight_", str20, "_load"));
                ofy ofyVar = ((b900) obj2).h;
                ofyVar.f(w7eVar);
                ofyVar.c(w7eVar);
                return Unit.a;
            case 24:
                vh00 vh00Var = (vh00) this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj tfjVar = (tfj) ((tnt) obj2).d;
                vh00Var.getClass();
                tfjVar.getClass();
                vi00 vi00Var = vh00Var.b;
                uh00 uh00Var = vh00Var.a;
                if (vi00Var == null) {
                    k530.f("trail recommendation api did not provide recommendation");
                    return null;
                }
                String str21 = uh00Var != null ? uh00Var.a : null;
                str = str21 != null ? str21 : "";
                vi00 vi00Var2 = vi00Var.getType() == vi00.e.Trail ? vi00Var : null;
                if (vi00Var2 != null) {
                    Object objC = yi00.c(vi00Var2);
                    Throwable thB = gct.b(objC);
                    if (thB != null) {
                        Object id = vi00Var.getId();
                        if (id == null) {
                            id = "UNKNOWN";
                        }
                        tfj.h(tfjVar, "TrailRecommendationResponseApiModelToDomain", rr4.j(id, "Couldn't convert recent trail, remote ID "), thB, null, null, 24);
                    }
                    if (objC instanceof fct) {
                        objC = null;
                    }
                    isb isbVar = (isb) objC;
                    if (isbVar != null) {
                        String str22 = uh00Var != null ? uh00Var.b : null;
                        if (Intrinsics.f(str22, "recommended")) {
                            xh00Var = xh00.Recommended;
                        } else {
                            xh00Var = Intrinsics.f(str22, "recently-viewed") ? xh00.RecentlyViewed : xh00.Unknown;
                        }
                        return new wh00(str, isbVar, xh00Var);
                    }
                }
                k530.f("invalid trail provided");
                return null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                jm00 jm00Var = (jm00) this.i;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b6x b6xVar = ((cm00) obj2).c;
                b6xVar.getClass();
                e6x e6xVar6 = b6xVar.c;
                do {
                    value3 = e6xVar6.getValue();
                } while (!e6xVar6.k(value3, jm00Var));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Map map = (Map) this.i;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((e6x) ((x46) obj2).g).l(map);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Set set = (Set) this.i;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((zv00) obj2).d.l(set);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                h110 h110Var = (h110) this.i;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                r110 r110Var = (r110) obj2;
                e6x e6xVar7 = r110Var.r;
                e6x e6xVar8 = r110Var.p;
                e6x e6xVar9 = r110Var.j;
                k03 k03Var = h110Var.a;
                if (k03Var != null && h110Var.b) {
                    do {
                        value8 = e6xVar9.getValue();
                    } while (!e6xVar9.k(value8, g210.a((g210) value8, new b210(k03Var), null, false, false, null, 30)));
                    do {
                        value9 = e6xVar8.getValue();
                    } while (!e6xVar8.k(value9, l03.a));
                    do {
                        value10 = e6xVar7.getValue();
                        ((Boolean) value10).getClass();
                    } while (!e6xVar7.k(value10, Boolean.TRUE));
                } else if (k03Var == null || !h110Var.c) {
                    f210 f210Var = ((g210) e6xVar9.getValue()).a;
                    if (f210Var != null) {
                        e6x e6xVar10 = r110Var.q;
                        do {
                            value6 = e6xVar10.getValue();
                        } while (!e6xVar10.k(value6, ei9.a((ei9) value6, false, null, null, 3)));
                    }
                    do {
                        value4 = e6xVar8.getValue();
                        key = f210Var != null ? f210Var.getKey() : null;
                    } while (!e6xVar8.k(value4, key instanceof i03 ? (i03) key : null));
                    do {
                        value5 = e6xVar7.getValue();
                        ((Boolean) value5).getClass();
                    } while (!e6xVar7.k(value5, Boolean.FALSE));
                } else {
                    do {
                        value7 = e6xVar9.getValue();
                    } while (!e6xVar9.k(value7, g210.a((g210) value7, new b210(k03Var), null, false, false, null, 30)));
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Long(((InputStream) ((els) this.i).b).skip(((dls) obj2).b));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7x(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7x(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
