package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.navigator.a;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import io.ktor.http.LinkHeader;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ykg implements ysw, vfy, h46, iyo, vrr, llh, x3o, thy, eml, kyw, uaa, ynx, g9y {
    public final /* synthetic */ byte b;
    public final Object c;

    public ykg(byte b) {
        this.b = b;
        switch (b) {
            case 9:
                this.c = new n6l(500L, (byte) 2);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                this.c = new ir5();
                break;
            default:
                this.c = al6.L(u8h.d, new bek((byte) 12));
                break;
        }
    }

    @Override // defpackage.vrr
    public void A() {
        Object value;
        krr krrVar = (krr) this.c;
        e6x e6xVar = krrVar.f;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, lrr.a((lrr) value, null, false, null, false, false, "Purchase canceled", null, null, 143)));
        krrVar.e.h = null;
    }

    @Override // defpackage.llh
    public void B(ckl cklVar, Object obj) {
        j0s j0sVar = (j0s) this.c;
        String strB = cklVar.b();
        if ("version".equals(strB)) {
            if (obj instanceof int[]) {
                j0sVar.b = (int[]) obj;
            }
        } else if ("multifileClassName".equals(strB)) {
            j0sVar.c = obj instanceof String ? (String) obj : null;
        }
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        syo syoVar = (syo) obj;
        kyo kyoVar = (kyo) this.c;
        syoVar.getClass();
        if (syoVar instanceof ryo) {
            return kyoVar.h.C(((ryo) syoVar).a);
        }
        if (syoVar instanceof qyo) {
            return kyoVar.k.C(((qyo) syoVar).a);
        }
        k530.a();
        return null;
    }

    @Override // defpackage.eml
    public File D() {
        return ((trv) this.c).c;
    }

    @Override // defpackage.llh
    public mlh E(ckl cklVar) {
        String strB = cklVar.b();
        if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
            return new i0s(this, (byte) 0);
        }
        if ("strings".equals(strB)) {
            return new i0s(this, (byte) 1);
        }
        return null;
    }

    @Override // defpackage.llh
    public llh F(jn4 jn4Var, ckl cklVar) {
        return null;
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H(rr4.l("plantext_", ((gm10) this.c).a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object I(yk6 yk6Var) {
        h4i h4iVar;
        if (yk6Var instanceof h4i) {
            h4iVar = (h4i) yk6Var;
            int i = h4iVar.j;
            if ((i & Level.ALL_INT) != 0) {
                h4iVar.j = i - Level.ALL_INT;
            } else {
                h4iVar = new h4i(this, yk6Var);
            }
        } else {
            h4iVar = new h4i(this, yk6Var);
        }
        Object objA = h4iVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = h4iVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            kpe kpeVar = (kpe) this.c;
            nee neeVar = nee.b;
            h4iVar.j = 1;
            objA = kpeVar.a(neeVar, h4iVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        return new p4i((i1r) objA, new bpy(R.string.download_area_null_state_description), new bpy(R.string.download_area_null_state_cta));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object J(z1m z1mVar, boolean z, long j, boolean z2, boolean z3, bb9 bb9Var, boolean z4, yk6 yk6Var) {
        jxq jxqVar;
        ArrayList arrayListY;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        w4u w4uVar = (w4u) this.c;
        if (yk6Var instanceof jxq) {
            jxqVar = (jxq) yk6Var;
            int i = jxqVar.p;
            if ((i & Level.ALL_INT) != 0) {
                jxqVar.p = i - Level.ALL_INT;
            } else {
                jxqVar = new jxq(this, yk6Var);
            }
        } else {
            jxqVar = new jxq(this, yk6Var);
        }
        Object obj = jxqVar.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jxqVar.p;
        if (i2 == 0) {
            arrayListY = rr4.y(obj);
            if (!z2) {
                arrayListY.add(new n0m(z1mVar));
            }
            if (bb9Var.f) {
                arrayListY.add(new p0m(y9a.b));
            } else {
                if (!bb9Var.e) {
                    if (bb9Var.d) {
                        iy5 iy5Var = iy5.Coros;
                        jxqVar.h = arrayListY;
                        jxqVar.i = arrayListY;
                        jxqVar.j = z;
                        jxqVar.k = z2;
                        jxqVar.l = z3;
                        jxqVar.m = z4;
                        jxqVar.p = 1;
                        Object objA = w4uVar.a(iy5Var, j, jxqVar);
                        if (objA != vo6Var) {
                            arrayList = arrayListY;
                            obj = objA;
                            arrayList3 = arrayList;
                            arrayList3.add(new q0m(((Number) obj).longValue()));
                            arrayListY = arrayList;
                        }
                    } else if (bb9Var.c) {
                        iy5 iy5Var2 = iy5.Garmin;
                        jxqVar.h = arrayListY;
                        jxqVar.i = arrayListY;
                        jxqVar.j = z;
                        jxqVar.k = z2;
                        jxqVar.l = z3;
                        jxqVar.m = z4;
                        jxqVar.p = 2;
                        Object objA2 = w4uVar.a(iy5Var2, j, jxqVar);
                        if (objA2 != vo6Var) {
                            arrayList = arrayListY;
                            obj = objA2;
                            arrayList2 = arrayList;
                            arrayList2.add(new r0m(((Number) obj).longValue()));
                            arrayListY = arrayList;
                        }
                    }
                    return vo6Var;
                }
                arrayListY.add(new s0m(iz4.j(oy0.Coros, oy0.Garmin)));
            }
        } else if (i2 == 1) {
            z4 = jxqVar.m;
            z3 = jxqVar.l;
            z2 = jxqVar.k;
            z = jxqVar.j;
            arrayList3 = jxqVar.i;
            arrayList = jxqVar.h;
            hzg.W(obj);
            arrayList3.add(new q0m(((Number) obj).longValue()));
            arrayListY = arrayList;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z4 = jxqVar.m;
            z3 = jxqVar.l;
            z2 = jxqVar.k;
            z = jxqVar.j;
            arrayList2 = jxqVar.i;
            arrayList = jxqVar.h;
            hzg.W(obj);
            arrayList2.add(new r0m(((Number) obj).longValue()));
            arrayListY = arrayList;
        }
        arrayListY.add(new x0m(z));
        if (z3) {
            arrayListY.add(z0m.d);
        }
        arrayListY.add(a1m.d);
        if (z2) {
            arrayListY.add(v0m.d);
        }
        if (z4) {
            arrayListY.add(c1m.d);
        }
        arrayListY.add(d1m.d);
        return arrayListY;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        NavigationView navigationView = (NavigationView) this.c;
        Rect rect = navigationView.c;
        if (rect == null) {
            rect = new Rect();
            navigationView.c = rect;
        }
        int iB = i530Var.b();
        f530 f530Var = i530Var.a;
        rect.set(iB, i530Var.d(), i530Var.c(), i530Var.a());
        uvl uvlVar = navigationView.h;
        uvlVar.getClass();
        int iD = i530Var.d();
        if (uvlVar.y != iD) {
            uvlVar.y = iD;
            int i = (uvlVar.c.getChildCount() == 0 && uvlVar.w) ? uvlVar.y : 0;
            NavigationMenuView navigationMenuView = uvlVar.b;
            navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = uvlVar.b;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, i530Var.a());
        tj20.c(i530Var, uvlVar.c);
        navigationView.setWillNotDraw(f530Var.n().equals(zng.e) || navigationView.b == null);
        navigationView.postInvalidateOnAnimation();
        return f530Var.c();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object L(Context context, long j, d50 d50Var, b77 b77Var, sgm sgmVar, yk6 yk6Var) {
        t9w t9wVar;
        d50 d50Var2;
        Function0 function0;
        sgm sgmVar2;
        long j2;
        d50 d50Var3;
        Context context2;
        Function0 function1;
        r7s r7sVar = (r7s) this.c;
        if (yk6Var instanceof t9w) {
            t9wVar = (t9w) yk6Var;
            int i = t9wVar.o;
            if ((i & Level.ALL_INT) != 0) {
                t9wVar.o = i - Level.ALL_INT;
            } else {
                t9wVar = new t9w(this, yk6Var);
            }
        } else {
            t9wVar = new t9w(this, yk6Var);
        }
        Object obj = t9wVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t9wVar.o;
        if (i2 == 0) {
            hzg.W(obj);
            t9wVar.h = context;
            d50Var2 = d50Var;
            t9wVar.i = d50Var2;
            function0 = b77Var;
            t9wVar.j = function0;
            sgmVar2 = sgmVar;
            t9wVar.k = sgmVar2;
            t9wVar.l = j;
            t9wVar.o = 1;
            if (r7sVar.d(t9wVar) != vo6Var) {
                j2 = j;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            long j3 = t9wVar.l;
            sgm sgmVar3 = t9wVar.k;
            function0 = t9wVar.j;
            d50 d50Var4 = t9wVar.i;
            Context context3 = t9wVar.h;
            hzg.W(obj);
            d50Var2 = d50Var4;
            sgmVar2 = sgmVar3;
            context = context3;
            j2 = j3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = t9wVar.j;
            d50 d50Var5 = t9wVar.i;
            Context context4 = t9wVar.h;
            hzg.W(obj);
            d50Var3 = d50Var5;
            context2 = context4;
        }
        if (((Boolean) obj).booleanValue()) {
            int i3 = NavigatorActivity.K;
            context2.startActivity(vo5.e(context2, null, null, null, null, null, null, d50Var3, 126));
        } else {
            function1.invoke();
        }
        return Unit.a;
        t9wVar.h = context;
        t9wVar.i = d50Var2;
        t9wVar.j = function0;
        t9wVar.k = null;
        t9wVar.l = j2;
        t9wVar.o = 2;
        Object objP = r7sVar.p(j2, sgmVar2, 0L, false, t9wVar);
        if (objP != vo6Var) {
            d50Var3 = d50Var2;
            context2 = context;
            obj = objP;
            function1 = function0;
            if (((Boolean) obj).booleanValue()) {
                int i4 = NavigatorActivity.K;
                context2.startActivity(vo5.e(context2, null, null, null, null, null, null, d50Var3, 126));
            } else {
                function1.invoke();
            }
            return Unit.a;
        }
        return vo6Var;
    }

    @Override // defpackage.vrr
    public void M(yqr yqrVar) {
        Object value;
        StringBuilder sb;
        yqrVar.getClass();
        krr krrVar = (krr) this.c;
        e6x e6xVar = krrVar.f;
        do {
            value = e6xVar.getValue();
            String str = yqrVar.a;
            new StringBuilder("Order ID: ").append(str);
            sb = new StringBuilder("Order ID: ".concat(str));
            sb.append('\n');
            sb.append("Package Name: " + yqrVar.b);
            sb.append('\n');
            sb.append("Product ID: " + yqrVar.c);
            sb.append('\n');
            sb.append("Purchase Time: " + yqrVar.d);
            sb.append('\n');
        } while (!e6xVar.k(value, lrr.a((lrr) value, null, false, null, false, false, null, "Purchase successful: ".concat(sb.toString()), null, 143)));
        krrVar.e.h = null;
    }

    public void N(pd00 pd00Var, List list) {
        pd00Var.getClass();
        a aVar = ((dsm) this.c).h;
        aVar.getClass();
        aVar.L6(new usm(aVar.p, pd00Var, list));
    }

    public void O(float f, float f2, float f3) {
        vbq vbqVar = (vbq) this.c;
        if (vbqVar.g() < vbqVar.f || f < 1.0f) {
            vbqVar.n.postScale(f, f, f2, f3);
            vbqVar.b();
        }
    }

    @Override // defpackage.kyw
    public Iterator a(zxm zxmVar, CharSequence charSequence) {
        return new jyw(this, zxmVar, charSequence, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ba A[SYNTHETIC] */
    public List b(b1l b1lVar) {
        int i;
        int i2;
        int i3;
        xmm xmmVar;
        tmm tmmVar;
        b1lVar.getClass();
        if (!b1lVar.isEmpty()) {
            List list = b1lVar.c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((z0l) it.next()).b()) {
                        if (b1lVar.n() > 321868.89957851265d) {
                            break;
                        }
                        ArrayList arrayList = new ArrayList(jz4.q(10, b1lVar));
                        s3 s3Var = new s3(b1lVar, (byte) 0);
                        while (s3Var.hasNext()) {
                            y0l y0lVar = (y0l) s3Var.next();
                            float f = (float) y0lVar.b;
                            n3l n3lVar = y0lVar.a.d;
                            arrayList.add(new q0a((int) y0lVar.c, f, n3lVar != null ? (float) n3lVar.a : 0.0f));
                        }
                        p0a p0aVar = (p0a) this.c;
                        p0aVar.getClass();
                        ofy ofyVar = p0aVar.a;
                        tfj.i(ofyVar.a(), "ElevationGradeDifficultyCalculator", d6e.i(System.currentTimeMillis(), "Grade difficulty calculation begin: "), null, 12);
                        int i4 = 1;
                        int iMax = Math.max((int) (((double) ((q0a) CollectionsKt.d0(arrayList)).a) * 0.001d), 1);
                        ArrayList arrayList2 = new ArrayList();
                        if (arrayList.size() <= 1) {
                            i = 1;
                        } else {
                            q0a q0aVar = (q0a) arrayList.get(0);
                            q0a q0aVar2 = (q0a) arrayList.get(1);
                            float f2 = q0aVar.a;
                            float f3 = q0aVar.b;
                            n0a n0aVar = o0a.Companion;
                            float f4 = q0aVar2.c;
                            n0aVar.getClass();
                            float f5 = 2.0f;
                            o0a o0aVar = f4 > 2.0f ? o0a.UP : f4 < -2.0f ? o0a.DOWN : o0a.FLAT;
                            int size = arrayList.size();
                            int i5 = 0;
                            float f6 = f2;
                            int i6 = 1;
                            while (i6 < size) {
                                q0a q0aVar3 = (q0a) arrayList.get(i6);
                                int i7 = iMax % 2 == 0 ? iMax + 1 : iMax;
                                float f7 = f5;
                                int i8 = i7 / 2;
                                int i9 = i4;
                                float f8 = 0.0f;
                                float f9 = 0.0f;
                                int i10 = 0;
                                while (i10 < i7) {
                                    int i11 = i6 + (i10 < i8 ? (i10 + 1) * (-1) : i10 == i8 ? 0 : i7 - i10);
                                    int i12 = i11 - 1;
                                    ofy ofyVar2 = ofyVar;
                                    if (i11 >= 0 && i11 < arrayList.size() && i12 >= 0 && i11 < arrayList.size()) {
                                        q0a q0aVar4 = (q0a) arrayList.get(i11);
                                        q0a q0aVar5 = (q0a) arrayList.get(i12);
                                        int i13 = q0aVar4.c;
                                        float f10 = q0aVar4.a - q0aVar5.a;
                                        f9 = (i13 * f10) + f9;
                                        f8 += f10;
                                    }
                                    i10++;
                                    ofyVar = ofyVar2;
                                }
                                ofy ofyVar3 = ofyVar;
                                float f11 = f8 == 0.0f ? 0.0f : f9 / f8;
                                o0a.Companion.getClass();
                                o0a o0aVar2 = f11 > f7 ? o0a.UP : f11 < -2.0f ? o0a.DOWN : o0a.FLAT;
                                if (o0aVar != o0aVar2 || i6 == arrayList.size() - 1) {
                                    float f12 = q0aVar3.a;
                                    float f13 = q0aVar3.b;
                                    float f14 = ((f13 - f3) / (f12 - f6)) * 100.0f;
                                    f3f.Companion.getClass();
                                    i2 = i6;
                                    arrayList2.add(new r0a(f6, f12, f14 > 11.0f ? f3f.HARD : f14 > 6.0f ? f3f.MODERATE : f3f.EASY, i5, i2));
                                    o0aVar = o0aVar2;
                                    f3 = f13;
                                    f6 = f12;
                                    i5 = i2;
                                } else {
                                    i2 = i6;
                                }
                                i6 = i2 + 1;
                                f5 = f7;
                                i4 = i9;
                                ofyVar = ofyVar3;
                            }
                            i = i4;
                            tfj.i(ofyVar.a(), "ElevationGradeDifficultyCalculator", d6e.i(System.currentTimeMillis(), "Grade difficulty calculation end: "), null, 12);
                        }
                        double dN = b1lVar.n() * 0.009999999776482582d;
                        float fN = (float) b1lVar.n();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : arrayList2) {
                            r0a r0aVar = (r0a) obj;
                            if (r0aVar.b - r0aVar.a > dN && r0aVar.c != f3f.EASY) {
                                arrayList3.add(obj);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int i14 = 0;
                        for (Object obj2 : arrayList3) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                iz4.p();
                                throw null;
                            }
                            r0a r0aVar2 = (r0a) obj2;
                            int i16 = r0aVar2.d;
                            int i17 = r0aVar2.e;
                            y0l y0lVar2 = b1lVar.get(i16);
                            y0l y0lVar3 = b1lVar.get(i17);
                            double d = y0lVar3.b - y0lVar2.b;
                            double dK = b1l.k(b1lVar, r0aVar2.d);
                            double dK2 = b1l.k(b1lVar, i17);
                            f3f f3fVar = r0aVar2.c;
                            if (f3fVar != null) {
                                int i18 = y3j.a[f3fVar.ordinal()];
                                i3 = i;
                                if (i18 == i3) {
                                    tmmVar = tmm.Steep;
                                } else if (i18 == 2) {
                                    tmmVar = tmm.Moderate;
                                } else {
                                    if (i18 != 3) {
                                        k530.a();
                                        return null;
                                    }
                                    tmmVar = null;
                                }
                                if (tmmVar != null) {
                                    String strValueOf = String.valueOf(i14);
                                    strValueOf.getClass();
                                    wmm wmmVar = wmm.Ascent;
                                    double d2 = y0lVar2.b;
                                    umm ummVar = new umm(((float) d2) / fN, d2, dK);
                                    double d3 = y0lVar3.b;
                                    xmmVar = new xmm(strValueOf, tmmVar, d, dK2 - dK, ummVar, new umm(((float) d3) / fN, d3, dK2), wmmVar);
                                }
                                if (xmmVar != null) {
                                    arrayList4.add(xmmVar);
                                }
                                i14 = i15;
                                i = i3;
                            } else {
                                i3 = i;
                            }
                            xmmVar = null;
                            if (xmmVar != null) {
                                arrayList4.add(xmmVar);
                            }
                            i14 = i15;
                            i = i3;
                        }
                        return arrayList4;
                    }
                }
            }
        }
        return y9a.b;
    }

    public i2 c(swk swkVar) {
        uc50 uc50Var;
        uc50[] uc50VarArr = (uc50[]) ((kz2) this.c).d;
        Object objG = null;
        if (uc50VarArr.length != 0 && (uc50Var = uc50VarArr[Math.abs(swkVar.hashCode()) % uc50VarArr.length]) != null) {
            objG = uc50Var.g(swkVar);
        }
        return (i2) objG;
    }

    public t8o d(Context context, double d, double d2) {
        Intent intent;
        Object next;
        ofy ofyVar = (ofy) this.c;
        context.getClass();
        Locale locale = Locale.US;
        String str = String.format(locale, "%f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        String str2 = String.format(locale, "%f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
        String strJ = u.j("https://www.google.com/maps/dir/?api=1&destination=", str, ",", str2);
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(u.j("geo:0,0?q=", str, ",", str2)));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent2, 0);
        listQueryIntentActivities.getClass();
        int size = listQueryIntentActivities.size();
        if (size == 0) {
            tfj.b(ofyVar.a(), "OpenDirectionsChooserUseCase", "No navigation apps available, opening in browser", null, 12);
            intent = new Intent("android.intent.action.VIEW", Uri.parse(strJ));
        } else if (size != 1) {
            Iterator<T> it = listQueryIntentActivities.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((ResolveInfo) next).activityInfo.packageName, "com.google.android.apps.maps"));
            ResolveInfo resolveInfo = (ResolveInfo) next;
            tfj.b(ofyVar.a(), "OpenDirectionsChooserUseCase", "Multiple navigation apps available, opening chooser", null, 12);
            intent = Intent.createChooser(intent2, null);
            if (resolveInfo != null) {
                intent.getClass();
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                intent.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", new ComponentName[]{new ComponentName(activityInfo.packageName, activityInfo.name)});
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(strJ));
                ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                intent3.setClassName(activityInfo2.packageName, activityInfo2.name);
                intent.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent3});
            }
            intent.getClass();
        } else {
            ResolveInfo resolveInfo2 = listQueryIntentActivities.get(0);
            resolveInfo2.getClass();
            ResolveInfo resolveInfo3 = resolveInfo2;
            String str3 = resolveInfo3.activityInfo.packageName;
            tfj.b(ofyVar.a(), "OpenDirectionsChooserUseCase", rr4.l("Only one navigation app available, opening ", str3), null, 12);
            if (Intrinsics.f(str3, "com.google.android.apps.maps")) {
                intent2 = new Intent("android.intent.action.VIEW", Uri.parse(strJ));
                ActivityInfo activityInfo3 = resolveInfo3.activityInfo;
                intent2.setClassName(activityInfo3.packageName, activityInfo3.name);
            }
            intent = intent2;
        }
        try {
            context.startActivity(intent);
            return s8o.a;
        } catch (ActivityNotFoundException e) {
            tfj.k(ofyVar.a(), "OpenDirectionsChooserUseCase", "Error starting activity", e, null, null, 24);
            return r8o.a;
        }
    }

    @Override // defpackage.eml
    public File e() {
        return ((trv) this.c).e;
    }

    @Override // defpackage.eml
    public fq6 f() {
        k930 k930Var = ((trv) this.c).a;
        if (k930Var != null) {
            return (fq6) k930Var.d;
        }
        return null;
    }

    @Override // defpackage.vfy
    public void g(eaz eazVar, ruw ruwVar, ivw ivwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        mgj mgjVar = (mgj) this.c;
        long jG = mgjVar.g(eazVar);
        mgjVar.r(eazVar);
        mgjVar.p(eazVar, "Split", ruwVar, d6e.B(mgj.b(mgjVar.g(eazVar), jG), " - ", ivwVar.getName()));
    }

    @Override // defpackage.thy
    public String getName() {
        return "select_plan_component";
    }

    /* JADX WARN: Code duplicated, block: B:128:0x022b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0177  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v4, types: [y9a] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.util.List] */
    public bpp i(String str) {
        nfx nfxVar;
        Map map;
        boolean z;
        int i;
        int i2;
        String str2;
        String strH;
        ArrayList arrayList;
        ?? arrayList2;
        String strK;
        str.getClass();
        bah bahVarG = l9h.g((k9h) ((t9h) this.c).b(o9h.a, str));
        Object obj = bahVarG.get("metadata");
        bah bahVar = obj instanceof bah ? (bah) obj : null;
        Object obj2 = bahVarG.get(RtspHeaders.Values.LAYERS);
        Iterable<k9h> iterable = obj2 instanceof w8h ? (w8h) obj2 : null;
        List list = ejk.a;
        if (iterable == null) {
            iterable = y9a.b;
        }
        ArrayList arrayList3 = new ArrayList();
        for (k9h k9hVar : iterable) {
            bah bahVar2 = k9hVar instanceof bah ? (bah) k9hVar : null;
            if (bahVar2 != null) {
                arrayList3.add(bahVar2);
            }
        }
        Object obj3 = bahVarG.get("sources");
        Map map2 = obj3 instanceof bah ? (bah) obj3 : null;
        if (map2 == null) {
            map2 = aaa.b;
            map2.getClass();
        }
        ArrayList arrayList4 = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            String str3 = (String) entry.getKey();
            k9h k9hVar2 = (k9h) entry.getValue();
            bah bahVar3 = k9hVar2 instanceof bah ? (bah) k9hVar2 : null;
            String strC = bahVar3 != null ? ejk.c(bahVar3, RtspHeaders.Values.URL) : null;
            String strC2 = bahVar3 != null ? ejk.c(bahVar3, LinkHeader.Parameters.Type) : null;
            List list2 = djk.a;
            if (strC == null || !c.t(strC, "mapbox://", false)) {
                arrayList2 = y9a.b;
            } else {
                List listB0 = StringsKt.b0(StringsKt.Y("mapbox://", strC), new char[]{','});
                ArrayList arrayList5 = new ArrayList(jz4.q(10, listB0));
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    arrayList5.add(StringsKt.r0((String) it.next()).toString());
                }
                arrayList2 = new ArrayList();
                for (Object obj4 : arrayList5) {
                    if (!StringsKt.T((String) obj4)) {
                        arrayList2.add(obj4);
                    }
                }
            }
            ?? r18 = arrayList2;
            k9h k9hVar3 = bahVar3 != null ? (k9h) bahVar3.get("tiles") : null;
            Iterable<k9h> iterable2 = k9hVar3 instanceof w8h ? (w8h) k9hVar3 : null;
            if (iterable2 == null) {
                iterable2 = y9a.b;
            }
            ArrayList arrayList6 = new ArrayList();
            for (k9h k9hVar4 : iterable2) {
                hah hahVar = k9hVar4 instanceof hah ? (hah) k9hVar4 : null;
                if (hahVar == null) {
                    strK = null;
                } else {
                    if (!hahVar.l()) {
                        hahVar = null;
                    }
                    if (hahVar != null) {
                        strK = hahVar.k();
                    } else {
                        strK = null;
                    }
                }
                if (strK != null) {
                    arrayList6.add(strK);
                }
            }
            arrayList4.add(new zop(str3, strC2, strC, r18, arrayList6, bahVar3 != null ? ejk.b(bahVar3, "minzoom") : null, bahVar3 != null ? ejk.b(bahVar3, "maxzoom") : null, bahVar3 != null ? ejk.b(bahVar3, "tileSize") : null, bahVar3 != null ? ejk.c(bahVar3, "scheme") : null));
        }
        String strC3 = ejk.c(bahVarG, "sprite");
        String strC4 = ejk.c(bahVarG, "owner");
        String strC5 = ejk.c(bahVarG, "id");
        nfx nfxVar2 = (strC4 == null || StringsKt.T(strC4) || strC5 == null || StringsKt.T(strC5)) ? null : new nfx(strC4, strC5);
        if (strC3 != null) {
            List list3 = djk.a;
            if (c.t(strC3, "mapbox://sprites/", false)) {
                List listB1 = StringsKt.b0(StringsKt.Y("mapbox://sprites/", strC3), new char[]{'/'});
                String str4 = (String) CollectionsKt.W(0, listB1);
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = (String) CollectionsKt.W(1, listB1);
                String str6 = str5 != null ? str5 : "";
                if (StringsKt.T(str4) || StringsKt.T(str6)) {
                    nfxVar = null;
                } else {
                    nfxVar = new nfx(str4, str6);
                }
            } else {
                nfxVar = null;
            }
        } else {
            nfxVar = null;
        }
        String strC6 = ejk.c(bahVarG, "name");
        Integer numB = ejk.b(bahVarG, "version");
        String strC7 = ejk.c(bahVarG, "created");
        String strC8 = ejk.c(bahVarG, "modified");
        nfx nfxVar3 = nfxVar;
        String strC9 = ejk.c(bahVarG, "visibility");
        Boolean boolA = ejk.a(bahVarG, "protected");
        Boolean boolA2 = ejk.a(bahVarG, "draft");
        String strC10 = ejk.c(bahVarG, "glyphs");
        if (bahVar != null) {
            map = bahVar;
        } else {
            map = aaa.b;
            map.getClass();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            Iterator it3 = it2;
            String str7 = (String) entry2.getKey();
            String str8 = strC7;
            if (Intrinsics.f(str7, "mapbox:groups")) {
                arrayList = arrayList3;
            } else {
                List list4 = ejk.a;
                arrayList = arrayList3;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    Iterator it4 = list4.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            Iterator it5 = it4;
                            if (c.t(str7, (String) it4.next(), false)) {
                                linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                break;
                            }
                            it4 = it5;
                        }
                    }
                }
                strC7 = str8;
                it2 = it3;
                arrayList3 = arrayList;
            }
            strC7 = str8;
            it2 = it3;
            arrayList3 = arrayList;
        }
        String str9 = strC7;
        ArrayList arrayList7 = arrayList3;
        ArrayList arrayList8 = new ArrayList(linkedHashMap.size());
        Iterator it6 = linkedHashMap.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it6.next();
            String str10 = (String) entry3.getKey();
            k9h k9hVar5 = (k9h) entry3.getValue();
            Iterator it7 = it6;
            if (k9hVar5 != null) {
                ArrayList arrayList9 = arrayList4;
                if (k9hVar5 instanceof hah) {
                    strH = ((hah) k9hVar5).k();
                } else if (k9hVar5 instanceof w8h) {
                    strH = rr4.h(((w8h) k9hVar5).b.size(), " entries");
                } else if (k9hVar5 instanceof bah) {
                    strH = rr4.h(((bah) k9hVar5).b.size(), " keys");
                }
                arrayList8.add(new o2l(str10, strH));
                it6 = it7;
                arrayList4 = arrayList9;
            }
            k530.a();
            return null;
        }
        ArrayList arrayList10 = arrayList4;
        List listB2 = CollectionsKt.B0(arrayList8, new lff((byte) 25));
        if (bahVar != null ? Intrinsics.f(ejk.a(bahVar, "mapbox:autocomposite"), Boolean.TRUE) : false) {
            z = true;
        } else {
            if (!arrayList10.isEmpty()) {
                Iterator it8 = arrayList10.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        if (Intrinsics.f(((zop) it8.next()).a, "composite")) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        int size = arrayList7.size();
        if (arrayList7.isEmpty()) {
            i = 0;
        } else {
            Iterator it9 = arrayList7.iterator();
            i = 0;
            while (it9.hasNext()) {
                Object obj5 = ((bah) it9.next()).get("layout");
                bah bahVar4 = obj5 instanceof bah ? (bah) obj5 : null;
                if (Intrinsics.f(bahVar4 != null ? ejk.c(bahVar4, "visibility") : null, "none") && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        ArrayList arrayList11 = new ArrayList();
        Iterator it10 = arrayList7.iterator();
        while (it10.hasNext()) {
            Object obj6 = ((bah) it10.next()).get("metadata");
            bah bahVar5 = obj6 instanceof bah ? (bah) obj6 : null;
            String strC11 = bahVar5 != null ? ejk.c(bahVar5, "mapbox:group") : null;
            if (strC11 != null) {
                arrayList11.add(strC11);
            }
        }
        int size2 = CollectionsKt.M0(CollectionsKt.P0(arrayList11)).size();
        ArrayList arrayList12 = new ArrayList();
        Iterator it11 = arrayList7.iterator();
        while (it11.hasNext()) {
            String strC12 = ejk.c((bah) it11.next(), LinkHeader.Parameters.Type);
            if (strC12 != null) {
                arrayList12.add(strC12);
            }
        }
        Map mapA = q8f.a(new k3a(arrayList12));
        ArrayList arrayList13 = new ArrayList(mapA.size());
        for (Map.Entry entry4 : mapA.entrySet()) {
            arrayList13.add(new o2l((String) entry4.getKey(), String.valueOf(((Number) entry4.getValue()).intValue())));
            listB2 = listB2;
        }
        List list5 = listB2;
        List listB3 = CollectionsKt.B0(arrayList13, new ne6(new lff((byte) 24), HttpConstants.CR));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj7 : arrayList7) {
            List list6 = listB3;
            String strC13 = ejk.c((bah) obj7, "source-layer");
            if (strC13 == null) {
                strC13 = "(background)";
            }
            Object arrayList14 = linkedHashMap2.get(strC13);
            if (arrayList14 == null) {
                arrayList14 = new ArrayList();
                linkedHashMap2.put(strC13, arrayList14);
            }
            ((List) arrayList14).add(obj7);
            listB3 = list6;
        }
        List list7 = listB3;
        ArrayList arrayList15 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry5 : linkedHashMap2.entrySet()) {
            String str11 = (String) entry5.getKey();
            List list8 = (List) entry5.getValue();
            Iterator it12 = list8.iterator();
            while (true) {
                if (!it12.hasNext()) {
                    i2 = size2;
                    str2 = null;
                    break;
                }
                i2 = size2;
                String strC14 = ejk.c((bah) it12.next(), "source");
                if (strC14 != null) {
                    str2 = strC14;
                    break;
                }
                size2 = i2;
            }
            int size3 = list8.size();
            List list9 = list8;
            ArrayList arrayList16 = new ArrayList();
            Iterator it13 = list9.iterator();
            while (it13.hasNext()) {
                String strC15 = ejk.c((bah) it13.next(), LinkHeader.Parameters.Type);
                if (strC15 != null) {
                    arrayList16.add(strC15);
                }
            }
            List listA0 = CollectionsKt.A0(CollectionsKt.M0(CollectionsKt.P0(arrayList16)));
            ArrayList arrayList17 = new ArrayList();
            Iterator it14 = list9.iterator();
            while (it14.hasNext()) {
                Integer numB2 = ejk.b((bah) it14.next(), "minzoom");
                if (numB2 != null) {
                    arrayList17.add(numB2);
                }
            }
            Integer num = (Integer) CollectionsKt.k0(arrayList17);
            ArrayList arrayList18 = new ArrayList();
            Iterator it15 = list9.iterator();
            while (it15.hasNext()) {
                Integer numB3 = ejk.b((bah) it15.next(), "maxzoom");
                if (numB3 != null) {
                    arrayList18.add(numB3);
                }
            }
            arrayList15.add(new app(str11, str2, size3, listA0, num, (Integer) CollectionsKt.g0(arrayList18)));
            size2 = i2;
        }
        return new bpp(nfxVar2, nfxVar3, strC6, numB, str9, strC8, strC9, boolA, boolA2, strC3, strC10, list5, z, arrayList10, size, i, size2, list7, CollectionsKt.B0(arrayList15, new ne6((Object) new lff((byte) 26), (byte) 14)));
    }

    @Override // defpackage.vfy
    public void n(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        String strM = d6e.m(hvwVar.a, " (start)");
        mgj mgjVar = (mgj) this.c;
        long jG = mgjVar.g(eazVar);
        mgjVar.r(eazVar);
        mgjVar.p(eazVar, "Split", ruwVar, d6e.B(mgj.b(mgjVar.g(eazVar), jG), " - ", strM));
    }

    @Override // defpackage.eml
    public File o() {
        return (File) ((trv) this.c).a.c;
    }

    @Override // defpackage.eml
    public File p() {
        return ((trv) this.c).b;
    }

    @Override // defpackage.uaa
    public boolean q(Object obj, File file, bbo bboVar) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        lwh lwhVar = (lwh) this.c;
        byte[] bArr = (byte[]) lwhVar.d(AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        lwhVar.i(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        lwhVar.i(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                lwhVar.i(bArr);
                return true;
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.vrr
    public void r(sqr sqrVar) {
        Object value;
        krr krrVar = (krr) this.c;
        e6x e6xVar = krrVar.f;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, lrr.a((lrr) value, null, false, null, false, false, "Purchase error: " + sqrVar, null, null, 143)));
        krrVar.e.h = null;
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        syo syoVar = (syo) obj;
        kyo kyoVar = (kyo) this.c;
        syoVar.getClass();
        if (syoVar instanceof ryo) {
            return kyoVar.h.s(u7fVar, ((ryo) syoVar).a);
        }
        if (syoVar instanceof qyo) {
            return kyoVar.k.s(u7fVar, ((qyo) syoVar).a);
        }
        k530.a();
        return null;
    }

    @Override // defpackage.eml
    public File t() {
        return ((trv) this.c).d;
    }

    public String toString() {
        switch (this.b) {
            case 3:
                StringBuilder sb = new StringBuilder();
                qxh qxhVar = (qxh) this.c;
                sb.append(qxhVar);
                sb.append(": ");
                sb.append(((Map) bb20.V(qxhVar.k, qxh.o[0])).keySet());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.eml
    public File u() {
        return ((trv) this.c).f;
    }

    @Override // defpackage.vrr
    public void v() {
        Object value;
        e6x e6xVar = ((krr) this.c).f;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, lrr.a((lrr) value, null, false, null, false, true, null, null, null, 143)));
    }

    @Override // defpackage.h46
    public ddw x(String str) {
        str.getClass();
        cdo cdoVar = (cdo) this.c;
        cdoVar.getClass();
        ddw<e56> connectionByCursor = cdoVar.a.getConnectionByCursor(str);
        connectionByCursor.getClass();
        return connectionByCursor.l(tvu.a);
    }

    @Override // defpackage.vfy
    public void y(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        String strM = d6e.m(hvwVar.a, " (end)");
        mgj mgjVar = (mgj) this.c;
        long jG = mgjVar.g(eazVar);
        mgjVar.r(eazVar);
        mgjVar.p(eazVar, "Split", ruwVar, d6e.B(mgj.b(mgjVar.g(eazVar), jG), " - ", strM));
    }

    @Override // defpackage.h46
    public ddw z(boolean z) {
        cdo cdoVar = (cdo) this.c;
        return cdoVar.a.getBlockedConnections().l(cdoVar.f);
    }

    @Override // defpackage.llh
    public void l() {
    }

    public ykg(ybp ybpVar) {
        this.b = (byte) 14;
        ybpVar.getClass();
        this.c = ybpVar;
    }

    public ykg(r7s r7sVar) {
        this.b = (byte) 25;
        r7sVar.getClass();
        this.c = r7sVar;
    }

    public ykg(w4u w4uVar) {
        this.b = (byte) 16;
        w4uVar.getClass();
        this.c = w4uVar;
    }

    public ykg(p0a p0aVar) {
        this.b = (byte) 5;
        p0aVar.getClass();
        this.c = p0aVar;
    }

    @Override // defpackage.llh
    public void m(ckl cklVar, mn4 mn4Var) {
    }

    public ykg(Context context) {
        this.b = (byte) 1;
        this.c = new hn3(context, (byte) 2);
    }

    public ykg(e08 e08Var) {
        this.b = (byte) 11;
        e08Var.getClass();
        this.c = e08Var;
    }

    public /* synthetic */ ykg(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public ykg(jkh jkhVar) {
        this.b = (byte) 2;
        this.c = (IncorrectJpegMetadataQuirk) jkhVar.d(IncorrectJpegMetadataQuirk.class);
    }

    public ykg(ofy ofyVar) {
        this.b = (byte) 12;
        ofyVar.getClass();
        this.c = ofyVar;
    }

    public ykg(kpe kpeVar) {
        this.b = (byte) 4;
        kpeVar.getClass();
        this.c = kpeVar;
    }

    public ykg(d46 d46Var, cdo cdoVar) {
        this.b = (byte) 7;
        cdoVar.getClass();
        this.c = cdoVar;
    }

    @Override // defpackage.llh
    public void w(ckl cklVar, jn4 jn4Var, ckl cklVar2) {
    }
}
