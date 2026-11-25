package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.ui.navigator.GetDirectionsToTrailModalDialog;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.http.content.OutgoingContent;
import io.netty.handler.codec.http.HttpConstants;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.time.Clock;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gd8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gd8(bls blsVar, xyu xyuVar, bls blsVar2, cn8 cn8Var) {
        this.b = (byte) 1;
        this.c = blsVar;
        this.d = xyuVar;
        this.e = blsVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        byte b;
        n0d n0dVar;
        long j;
        lxm lxmVar;
        dhb dhbVar;
        wfi wfiVar;
        ji6 ji6VarB6;
        Context context;
        dhb dhbVar2;
        byte b2 = this.b;
        byte b3 = 18;
        byte b4 = 12;
        byte b5 = 5;
        byte b6 = 8;
        byte b7 = 6;
        byte b8 = 25;
        byte b9 = 4;
        byte b10 = 2;
        byte b11 = 0;
        Throwable th = null;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        boolean z7 = true;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b2) {
            case 0:
                id8 id8Var = (id8) obj4;
                ((ofu) obj).getClass();
                id8Var.g((cqa) obj3);
                return (List) khg.x0(id8Var.a, false, true, new yb8(id8Var, new zpa[]{(zpa) obj2}, b4));
            case 1:
                bls blsVar = (bls) obj4;
                se1 se1Var = (se1) obj;
                float fFloatValue = ((Number) ((nqw) se1Var.e).getValue()).floatValue() - blsVar.b;
                float fA = ((xyu) obj3).a(fFloatValue);
                blsVar.b = ((Number) ((nqw) se1Var.e).getValue()).floatValue();
                ((bls) obj2).b = ((Number) se1Var.b()).floatValue();
                if (Math.abs(fFloatValue - fA) > 0.5f) {
                    se1Var.a();
                }
                return Unit.a;
            case 2:
                Context context2 = (Context) obj3;
                qjy qjyVar = (qjy) obj2;
                jj6 jj6Var = (jj6) obj;
                List list = ((djy) obj4).a;
                int size = list.size();
                int i = 0;
                while (i < size) {
                    cjy cjyVar = (cjy) list.get(i);
                    if (cjyVar instanceof ljy) {
                        ljy ljyVar = (ljy) cjyVar;
                        jj6.b(jj6Var, new r07(ljyVar, b5), ljyVar.c == 0 ? null : new gh5(true, -1930700965, new fk7(ljyVar, z2 ? 1 : 0)), new bp5((Object) ljyVar, (Object) qjyVar, (byte) 25), 6);
                    } else if (cjyVar instanceof rjy) {
                        rjy rjyVar = (rjy) cjyVar;
                        if (context2 == null) {
                            b = 7;
                        } else {
                            int i2 = rjyVar.c;
                            TextClassification textClassification = rjyVar.b;
                            if (i2 < 0) {
                                r1x r1xVar = new r1x(textClassification, (byte) 17);
                                Drawable icon = textClassification.getIcon();
                                jj6.b(jj6Var, r1xVar, icon != null ? new gh5(true, -1123224187, new fk7(icon, (byte) 2)) : null, new ycv((Object) context2, (Object) textClassification, (byte) 27), 6);
                                b = 7;
                            } else {
                                RemoteAction remoteAction = textClassification.getActions().get(i2);
                                boolean z8 = i2 == 0;
                                r1x r1xVar2 = new r1x(remoteAction, b3);
                                gh5 gh5Var = (z8 || remoteAction.shouldShowIcon()) ? new gh5(true, -1261173016, new fk7(remoteAction, (byte) 3)) : null;
                                b = 7;
                                jj6.b(jj6Var, r1xVar2, gh5Var, new h0x(remoteAction, b), 6);
                            }
                        }
                    } else if (cjyVar instanceof pjy) {
                        jj6Var.a.add(cvt.b);
                    }
                    i++;
                    b3 = 18;
                    b5 = 5;
                }
                return Unit.a;
            case 3:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj4;
                nml nmlVar = (nml) obj3;
                snapshotStateList.add(nmlVar);
                return new as((pd9) obj2, nmlVar, snapshotStateList, b9);
            case 4:
                tfg tfgVar = (tfg) obj4;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, ta20.j, 3);
                byte b12 = 7;
                m0iVar.f(tfgVar.b.size(), new z5(new y89(b12), tfgVar, b12), new sk(tfgVar, (byte) 10), new gh5(true, 802480018, new fe8((List) tfgVar, obj3, obj2, (byte) (z3 ? 1 : 0))));
                return Unit.a;
            case 5:
                kr9 kr9Var = (kr9) obj3;
                jdq jdqVar = (jdq) obj2;
                idq idqVar = (idq) obj;
                boolean zH = ((ook) obj4).H();
                d21 d21Var = kr9Var.p;
                float fC = zH ? d21Var.d().c(kr9Var.p.h.getValue()) : d21Var.g();
                lbo lboVar = kr9Var.r;
                float f = lboVar == lbo.Horizontal ? fC : 0.0f;
                if (lboVar != lbo.Vertical) {
                    fC = 0.0f;
                }
                idqVar.h(jdqVar, gmk.b(f), gmk.b(fC), 0.0f);
                return Unit.a;
            case 6:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, (String) obj4);
                jiv.p(mivVar, -1.0f);
                jiv.c(mivVar, (String) obj3, new p37((vmd) obj2, b3));
                return Unit.a;
            case 7:
                i7a i7aVar = (i7a) obj4;
                eaz eazVar = (eaz) obj3;
                hvw hvwVar = (hvw) obj2;
                h7a h7aVar = (h7a) obj;
                h7aVar.getClass();
                f8a f8aVar = (f8a) i7aVar.c;
                String id = eazVar.getId();
                id.getClass();
                if (((ne20) f8aVar.f).m(id) == null) {
                    return null;
                }
                long jMillis = ((Clock) i7aVar.d).millis();
                f7a f7aVar = (f7a) h7aVar.b.computeIfAbsent(new g7a(eazVar, hvwVar.a), new gn5(new b7a(z5 ? 1 : 0), z4 ? 1 : 0));
                if (f7aVar.b == 0) {
                    f7aVar.d = jMillis;
                }
                f7aVar.c = jMillis;
                return f7aVar;
            case 8:
                ivw ivwVar = (ivw) obj4;
                v7a v7aVar = (v7a) obj;
                v7aVar.getClass();
                String name = ivwVar.getName();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                v7aVar.o(name, null, aaaVar);
                tfj.i(((f8a) obj3).e, "EmbracePerformanceLogger", "(" + ((eaz) obj2).getId() + ") Marked: " + ivwVar, null, 12);
                return Unit.a;
            case 9:
                ybb ybbVar = (ybb) obj4;
                ((gj9) obj).getClass();
                ybbVar.invoke((nbb) obj3);
                return new wx2(ybbVar, (xab) obj2, (byte) 2);
            case 10:
                q3c q3cVar = (q3c) obj4;
                ovb ovbVar = (ovb) obj3;
                ((r3c) obj).getClass();
                ug5 ug5Var = q3cVar.l;
                r3c r3cVarU4 = q3cVar.U4();
                ug5Var.getClass();
                r3cVarU4.getClass();
                ovbVar.getClass();
                return r3c.m(r3cVarU4, null, null, null, null, false, msw.a(r3cVarU4.g, false, ovbVar, (bpy) obj2, false, 9), null, false, false, null, null, null, null, false, false, null, false, false, false, null, null, null, null, 33554399);
            case 11:
                mfc mfcVar = (mfc) obj4;
                e20 e20Var = (e20) obj3;
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj2;
                psr psrVar = (psr) obj;
                psrVar.getClass();
                mfcVar.G6(new l07((byte) 21));
                if (psrVar instanceof osr) {
                    mfcVar.C6(new icc(e20Var, zonedDateTime));
                } else if (!psrVar.equals(msr.a) && !(psrVar instanceof lsr)) {
                    if (!(psrVar instanceof nsr)) {
                        k530.a();
                        return null;
                    }
                    mfcVar.B6(String.valueOf(((nsr) psrVar).a));
                }
                return Unit.a;
            case 12:
                tfg tfgVar2 = (tfg) obj4;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0iVar2.f(tfgVar2.b.size(), null, new sk(tfgVar2, HttpConstants.CR), new gh5(true, 2039820996, new fe8((List) tfgVar2, obj3, obj2, (byte) 2)));
                return Unit.a;
            case 13:
                n0d n0dVar2 = (n0d) obj4;
                h0d h0dVar = (h0d) obj3;
                sqw sqwVar = (sqw) obj2;
                m0i m0iVar3 = (m0i) obj;
                m0iVar3.getClass();
                int i3 = 0;
                for (Object obj5 : n0dVar2.getFilters()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw th;
                    }
                    r0d r0dVar = (r0d) obj5;
                    if (r0dVar != null) {
                        if (r0dVar instanceof q0d) {
                            q0d q0dVar = (q0d) r0dVar;
                            m0i.e(m0iVar3, Integer.valueOf(q0dVar.a.a.hashCode()), th, new gh5(true, -1931979023, new vr(q0dVar, new adb(1, h0dVar, h0d.class, "onRatingRangeChange", "onRatingRangeChange(Lkotlin/ranges/ClosedFloatingPointRange;)V", 0, (byte) 25), b8)), b10);
                            n0dVar = n0dVar2;
                        } else {
                            if (r0dVar instanceof o0d) {
                                o0d o0dVar = (o0d) r0dVar;
                                CharSequence charSequence = o0dVar.a.a;
                                Boolean bool = (Boolean) sqwVar.get(Integer.valueOf(charSequence.hashCode()));
                                boolean zBooleanValue = bool != null ? bool.booleanValue() : b11;
                                adb adbVar = new adb(1, h0dVar, h0d.class, "onSelectedChange", "onSelectedChange(Lcom/alltrails/filters/ui/FilterCheckboxOption;)V", 0, (byte) 26);
                                p2a p2aVar = new p2a(sqwVar, r0dVar, (byte) 23);
                                n0dVar = n0dVar2;
                                m0i.e(m0iVar3, Integer.valueOf(charSequence.hashCode()), th, new gh5(true, 882887491, new uu1(o0dVar, (byte) 24)), 2);
                                List list2 = o0dVar.c;
                                for (syc sycVar : zBooleanValue != 0 ? list2 : CollectionsKt.F0(3, list2)) {
                                    m0i.e(m0iVar3, Integer.valueOf(sycVar.a.a.hashCode()), null, new gh5(true, -1768742832, new vr(sycVar, adbVar, (byte) 24)), 2);
                                }
                                if (list2.size() > 3) {
                                    m0i.e(m0iVar3, fbu.f(charSequence.hashCode(), "showMoreLessButton-"), null, new gh5(true, 2088195486, new d0d(zBooleanValue, (Object) p2aVar, (byte) 0)), 2);
                                }
                            } else {
                                n0dVar = n0dVar2;
                                if (r0dVar instanceof p0d) {
                                    p0d p0dVar = (p0d) r0dVar;
                                    adb adbVar2 = new adb(1, h0dVar, h0d.class, "onSelectedChange", "onSelectedChange(Lcom/alltrails/filters/ui/FilterCheckboxOption;)V", 0, (byte) 27);
                                    m0i.e(m0iVar3, Integer.valueOf(p0dVar.a.a.hashCode()), null, new gh5(true, -1112129455, new uu1(p0dVar, (byte) 25)), 2);
                                    for (syc sycVar2 : p0dVar.c) {
                                        m0i.e(m0iVar3, Integer.valueOf(sycVar2.a.a.hashCode()), null, new gh5(true, -720941218, new vr(sycVar2, adbVar2, (byte) 26)), 2);
                                    }
                                } else {
                                    th = null;
                                }
                            }
                            b10 = 2;
                            th = null;
                        }
                        if (i3 < n0dVar.getFilters().size() - 1) {
                            m0i.e(m0iVar3, fbu.f(i3, "divider"), th, ml6.a, b10);
                        }
                        i3 = i4;
                        n0dVar2 = n0dVar;
                        b8 = 25;
                        b10 = 2;
                        b11 = 0;
                    }
                    k530.a();
                    return th;
                }
                return Unit.a;
            case 14:
                qnt qntVar = (qnt) obj4;
                cot cotVar = (cot) obj3;
                pjt pjtVar = (pjt) obj2;
                pnt pntVar = (pnt) obj;
                pntVar.getClass();
                if (pntVar.equals(mnt.c)) {
                    qntVar.w3(cotVar);
                } else {
                    if (!pntVar.equals(nnt.c)) {
                        if (pntVar instanceof ont) {
                            vgk.m(pntVar, " should not appear in first party review dropdown");
                            return null;
                        }
                        k530.a();
                        return null;
                    }
                    qntVar.B1(cotVar.e, cotVar.b, cotVar.a, pjtVar);
                }
                return Unit.a;
            case 15:
                fxd fxdVar = (fxd) obj4;
                Fragment fragment = (Fragment) obj3;
                nml nmlVar2 = (nml) obj2;
                l8i l8iVar = (l8i) obj;
                ArrayList arrayList = fxdVar.g;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.f(((Pair) it.next()).b, fragment.getTag())) {
                            b11 = 1;
                        }
                    }
                }
                if (l8iVar != null && b11 == 0) {
                    m7i lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
                    if (lifecycle.b().isAtLeast(k7i.CREATED)) {
                        lifecycle.a((k8i) fxdVar.i.invoke(nmlVar2));
                    }
                }
                return Unit.a;
            case 16:
                Integer num = (Integer) obj;
                num.getClass();
                ((Function1) obj4).invoke(num);
                Boolean bool2 = Boolean.TRUE;
                ((Function1) obj3).invoke(bool2);
                ((uhl) obj2).setValue(bool2);
                return Unit.a;
            case 17:
                cpy cpyVar = (cpy) obj4;
                List list3 = (List) obj3;
                gh5 gh5Var2 = (gh5) obj2;
                m0i m0iVar4 = (m0i) obj;
                m0iVar4.getClass();
                if (cpyVar != null) {
                    m0i.e(m0iVar4, null, null, new gh5(true, 1122648202, new pu5(cpyVar, z6 ? 1 : 0)), 3);
                }
                m0i.e(m0iVar4, null, null, new gh5(true, -42089891, new l9(gh5Var2, b9)), 3);
                m0i.e(m0iVar4, null, null, d0f.f, 3);
                if (!list3.isEmpty()) {
                    m0i.e(m0iVar4, null, null, new gh5(true, 2109151288, new ege(list3, b11)), 3);
                }
                return Unit.a;
            case 18:
                GetDirectionsToTrailModalDialog getDirectionsToTrailModalDialog = (GetDirectionsToTrailModalDialog) obj;
                getDirectionsToTrailModalDialog.getClass();
                getDirectionsToTrailModalDialog.s = (trm) obj4;
                getDirectionsToTrailModalDialog.t = (trm) obj3;
                getDirectionsToTrailModalDialog.u = (trm) obj2;
                return Unit.a;
            case 19:
                gqf gqfVar = (gqf) obj3;
                Function1 function1 = (Function1) obj2;
                ((gqf) obj).getClass();
                ((Function1) obj4).invoke(gqfVar);
                if (gqfVar instanceof eqf) {
                    j = ((eqf) gqfVar).f.a;
                } else {
                    if (!(gqfVar instanceof fqf)) {
                        k530.a();
                        return null;
                    }
                    j = -1;
                }
                function1.invoke(new q7e(j));
                return Unit.a;
            case 20:
                m1i m1iVar = (m1i) obj4;
                m0i m0iVar5 = (m0i) obj;
                m0iVar5.getClass();
                Class<m1i> cls = m1i.class;
                cd2.C(m0iVar5, m1iVar.e().b, new q2e(0, m1iVar, cls, "retry", "retry()V", 0, (byte) 22));
                m0i.g(m0iVar5, m1iVar.c(), new cpg(m1iVar), new gh5(true, 336739091, new nb(m1iVar, (gh5) obj3, (w5x) obj2, b6)), 4);
                cd2.C(m0iVar5, m1iVar.e().c, new q2e(0, m1iVar, cls, "retry", "retry()V", 0, (byte) 23));
                if (m1iVar.c() > 3) {
                    j15 j15VarE = m1iVar.e();
                    j15VarE.getClass();
                    if (j15VarE.c.a) {
                        m0iVar5.d("EndOfList", "EndOfList", nn1.c);
                    }
                }
                return Unit.a;
            case 21:
                return HttpCacheKt.mergedHeadersLookup$lambda$0((OutgoingContent) obj4, (Function1) obj3, (Function1) obj2, (String) obj);
            case 22:
                yug yugVar = (yug) obj3;
                isa isaVar = (isa) obj2;
                OutputStream outputStream = (OutputStream) obj;
                outputStream.getClass();
                egh envelopeSerializer = ((ebx) obj4).d.getEnvelopeSerializer();
                if (envelopeSerializer != null) {
                    yugVar.e.b(isaVar, envelopeSerializer, outputStream);
                } else {
                    Object obj6 = isaVar.e;
                    obj6.getClass();
                    Pair pair = (Pair) obj6;
                    byte[] bArr = (byte[]) pair.c;
                    String str = (String) pair.b;
                    bArr.getClass();
                    str.getClass();
                    try {
                        Charset charset = Charsets.UTF_8;
                        byte[] bytes = str.getBytes(charset);
                        bytes.getClass();
                        outputStream.write(bytes);
                        byte[] bytes2 = "\n".getBytes(charset);
                        bytes2.getClass();
                        outputStream.write(bytes2);
                        outputStream.write(bArr);
                        Unit unit = Unit.a;
                        outputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            vbh.o(outputStream, th2);
                            throw th3;
                        }
                    }
                }
                return Unit.a;
            case 23:
                float fFloatValue2 = ((Float) obj).floatValue();
                ((fqw) obj3).h(fFloatValue2);
                ((Function1) obj4).invoke(new at1(Double.valueOf(fFloatValue2)));
                ((fqw) obj2).h(0.15f);
                return Unit.a;
            case 24:
                l8i l8iVar2 = (l8i) obj4;
                els elsVar = new els();
                z7i z7iVar = new z7i((byte) 1, elsVar, (r8i) obj3, (Function1) obj2);
                l8iVar2.getLifecycle().a(z7iVar);
                return new as(l8iVar2, z7iVar, elsVar, b5);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                l8i l8iVar3 = (l8i) obj4;
                dxd dxdVar = new dxd((j7i) obj3, (uhl) obj2, z7 ? 1 : 0);
                l8iVar3.getLifecycle().a(dxdVar);
                return new wx2(l8iVar3, dxdVar, b6);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                l8i l8iVar4 = (l8i) obj4;
                els elsVar2 = new els();
                z7i z7iVar2 = new z7i((byte) 0, elsVar2, (y8i) obj3, (Function1) obj2);
                l8iVar4.getLifecycle().a(z7iVar2);
                return new as(l8iVar4, z7iVar2, elsVar2, b7);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Context context3 = (Context) obj4;
                wfi wfiVar2 = (wfi) obj3;
                g0r g0rVar = wfiVar2.d;
                lxm lxmVar2 = (lxm) obj2;
                tz00 tz00Var = (tz00) obj;
                tz00Var.getClass();
                List<rg6> list4 = (List) tz00Var.b;
                d4y d4yVar = (d4y) tz00Var.c;
                dhb dhbVar3 = (dhb) tz00Var.d;
                ArrayList arrayList2 = new ArrayList();
                for (rg6 rg6Var : list4) {
                    a64 a64Var = wfiVar2.m;
                    if (rg6Var != null) {
                        if (rg6Var instanceof qg6) {
                            t60 t60Var = ((qg6) rg6Var).a;
                            if (t60Var != null) {
                                lxmVar = lxmVar2;
                                d4y d4yVar2 = d4yVar;
                                dhb dhbVar4 = dhbVar3;
                                riz rizVarV = hct.v(t60Var, context3, d4yVar2, dhbVar4, w6v.BROAD, new qiz(g0rVar.e()), (208 & 64) != 0 ? null : null, lxmVar);
                                dhbVar2 = dhbVar4;
                                d4yVar = d4yVar2;
                                ji6VarB6 = new mi6(rizVarV);
                            } else {
                                lxmVar = lxmVar2;
                                dhbVar2 = dhbVar3;
                                ji6VarB6 = null;
                            }
                            wfiVar = wfiVar2;
                            dhbVar = dhbVar2;
                        } else {
                            lxmVar = lxmVar2;
                            dhb dhbVar5 = dhbVar3;
                            if (rg6Var instanceof ng6) {
                                d4y d4yVar3 = d4yVar;
                                dhbVar = dhbVar5;
                                d4yVar = d4yVar3;
                                ji6VarB6 = new mi6(hct.v(((ng6) rg6Var).d, context3, d4yVar3, dhbVar5, w6v.BROAD, new qiz(g0rVar.e()), (208 & 64) != 0 ? null : null, lxmVar));
                                wfiVar = wfiVar2;
                            } else {
                                dhbVar = dhbVar5;
                                if (rg6Var instanceof pg6) {
                                    b40 b40Var = ((pg6) rg6Var).a;
                                    boolean zA = a64Var.a(b40Var);
                                    context = context3;
                                    wfiVar = wfiVar2;
                                    ji6VarB6 = wfiVar.B6(b40Var, context, d4yVar, zA, lxmVar);
                                } else {
                                    wfiVar = wfiVar2;
                                    if (rg6Var instanceof mg6) {
                                        b40 b40Var2 = ((mg6) rg6Var).d;
                                        context = context3;
                                        ji6VarB6 = wfiVar.B6(b40Var2, context, d4yVar, a64Var.a(b40Var2), lxmVar);
                                    } else if (rg6Var instanceof og6) {
                                        ji6VarB6 = null;
                                    }
                                }
                                context3 = context;
                            }
                        }
                        if (ji6VarB6 != null) {
                            arrayList2.add(ji6VarB6);
                        }
                        wfiVar2 = wfiVar;
                        lxmVar2 = lxmVar;
                        dhbVar3 = dhbVar;
                    }
                    k530.a();
                    return null;
                }
                return arrayList2;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                wni wniVar = (wni) obj3;
                List list5 = (List) obj;
                list5.getClass();
                jpi jpiVar = ((nni) wniVar.n).a;
                jpiVar.getClass();
                Object objD = new qin(new vf3(new tr8(list5, z, jpiVar, new IAllTrailsService.IdArrayRequest((List<Long>) list5)), b10).E(jpiVar.z), new qni(new nwh((Object) wniVar, obj2, (byte) 11), b9), (byte) 1).I().d();
                objD.getClass();
                ((ArrayList) obj4).addAll((Collection) objD);
                return Unit.a;
            default:
                wni wniVar2 = (wni) obj4;
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                kvw kvwVar = ((lvw) obj3).d;
                yni.b.getClass();
                tfj.k(kvwVar, xni.b, "Error in sync", th4, null, null, 24);
                wniVar2.A(th4);
                ((ihn) obj2).b(th4);
                ((nni) wniVar2.n).d();
                return Unit.a;
        }
    }

    public /* synthetic */ gd8(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
