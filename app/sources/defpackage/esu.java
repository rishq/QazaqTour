package defpackage;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.StartActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class esu extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ esu(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        rk00 rk00Var;
        Object value8;
        rk00 rk00Var2;
        Object value9;
        rk00 rk00Var3;
        gyv gyvVar;
        Object value10;
        rk00 rk00Var4;
        Object value11;
        rk00 rk00Var5;
        String packageName;
        Object value12;
        ArrayList arrayList;
        Object value13;
        r0x r0xVar;
        byte b = this.b;
        m2w m2wVar = m2w.a;
        p2w p2wVar = p2w.a;
        n2w n2wVar = n2w.a;
        o2w o2wVar = o2w.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Continuation continuation = null;
        switch (b) {
            case 0:
                uo9 uo9Var = (uo9) obj;
                uo9Var.getClass();
                osu osuVar = (osu) ((pqu) this.receiver);
                osuVar.getClass();
                e6x e6xVar = osuVar.p;
                e6xVar.getClass();
                e6xVar.m(null, uo9Var);
                return Unit.a;
            case 1:
                l4n l4nVar = (l4n) obj;
                l4nVar.getClass();
                ((ivu) this.receiver).a(l4nVar);
                return Unit.a;
            case 2:
                l4n l4nVar2 = (l4n) obj;
                l4nVar2.getClass();
                ((ivu) this.receiver).c(l4nVar2);
                return Unit.a;
            case 3:
                l4n l4nVar3 = (l4n) obj;
                l4nVar3.getClass();
                ((ivu) this.receiver).a(l4nVar3);
                return Unit.a;
            case 4:
                l4n l4nVar4 = (l4n) obj;
                l4nVar4.getClass();
                ((ivu) this.receiver).c(l4nVar4);
                return Unit.a;
            case 5:
                String str = (String) obj;
                str.getClass();
                ((i2v) this.receiver).z2(str);
                return Unit.a;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                ((lf7) this.receiver).v5(str2);
                return Unit.a;
            case 7:
                String str3 = (String) obj;
                str3.getClass();
                ((lf7) this.receiver).b4(str3);
                return Unit.a;
            case 8:
                wbv wbvVar = (wbv) obj;
                wbvVar.getClass();
                ((lf7) this.receiver).V1(wbvVar);
                return Unit.a;
            case 9:
                q2w q2wVar = (q2w) obj;
                q2wVar.getClass();
                mf4 mf4Var = (mf4) this.receiver;
                tnt tntVar = mf4Var.f;
                e6x e6xVar2 = mf4Var.g;
                g1s g1sVar = mf4Var.h;
                if (q2wVar.equals(o2wVar)) {
                    ln1.f0((mr4) tntVar.b, null, null, new myv(tntVar, continuation, objArr2 == true ? 1 : 0), 3);
                } else if (q2wVar.equals(m2wVar)) {
                    ln1.f0(a930.G(mf4Var), null, null, new or(mf4Var, continuation, (byte) 11), 3);
                } else if (q2wVar.equals(n2wVar)) {
                    l3w l3wVar = ((nf4) g1sVar.b.getValue()).b;
                    if (l3wVar instanceof k3w) {
                        do {
                            value3 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value3, new nf4(((nf4) value3).a, k3w.b((k3w) l3wVar, false, null, null, 191))));
                    }
                    ln1.f0((mr4) tntVar.b, null, null, new myv(tntVar, continuation, b2), 3);
                } else if (q2wVar.equals(p2wVar)) {
                    l3w l3wVar2 = ((nf4) g1sVar.b.getValue()).b;
                    if (l3wVar2 instanceof k3w) {
                        do {
                            value2 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value2, new nf4(((nf4) value2).a, k3w.b((k3w) l3wVar2, false, null, null, 191))));
                    }
                } else if (q2wVar instanceof g2w) {
                    g2w g2wVar = (g2w) q2wVar;
                    final vyv vyvVar = g2wVar.a;
                    final int i = g2wVar.b;
                    if (vyvVar.equals(nyv.e) || vyvVar.equals(qyv.e) || vyvVar.equals(ryv.e) || vyvVar.equals(uyv.e) || vyvVar.equals(syv.e) || vyvVar.equals(pyv.e)) {
                        final Object[] objArr5 = objArr == true ? 1 : 0;
                        mf4Var.B6(new Function1() { // from class: lf4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                byte b3 = objArr5;
                                vyv vyvVar2 = vyvVar;
                                int i2 = i;
                                k3w k3wVar = (k3w) obj2;
                                switch (b3) {
                                    case 0:
                                        k3wVar.getClass();
                                        break;
                                    default:
                                        k3wVar.getClass();
                                        break;
                                }
                                return k3w.b(k3wVar, true, new fyv(i2, vyvVar2), null, 207);
                            }
                        });
                    } else if (!vyvVar.equals(oyv.e) && !vyvVar.equals(tyv.e)) {
                        k530.a();
                        return null;
                    }
                } else if (q2wVar instanceof h2w) {
                    h2w h2wVar = (h2w) q2wVar;
                    fyv fyvVar = h2wVar.a;
                    Bitmap bitmap = h2wVar.b;
                    l3w l3wVar3 = ((nf4) g1sVar.b.getValue()).b;
                    k3w k3wVar = l3wVar3 instanceof k3w ? (k3w) l3wVar3 : null;
                    if (Intrinsics.f(k3wVar != null ? k3wVar.f : null, fyvVar)) {
                        l3w l3wVar4 = ((nf4) g1sVar.b.getValue()).b;
                        if (l3wVar4 instanceof k3w) {
                            do {
                                value = e6xVar2.getValue();
                            } while (!e6xVar2.k(value, new nf4(((nf4) value).a, k3w.b((k3w) l3wVar4, false, null, null, 223))));
                        }
                        mf4Var.f.q(fyvVar.b, bitmap, gyv.Challenge, true, new jg2(0, mf4Var, mf4.class, "onAssetShareFinished", "onAssetShareFinished()V", 0, (byte) 7));
                    }
                }
                return Unit.a;
            case 10:
                q2w q2wVar2 = (q2w) obj;
                q2wVar2.getClass();
                t1x t1xVar = (t1x) this.receiver;
                tnt tntVar2 = t1xVar.h;
                e6x e6xVar3 = t1xVar.i;
                g1s g1sVar2 = t1xVar.j;
                if (q2wVar2.equals(o2wVar)) {
                    ln1.f0((mr4) tntVar2.b, null, null, new myv(tntVar2, continuation, objArr3 == true ? 1 : 0), 3);
                } else if (q2wVar2.equals(m2wVar)) {
                    ln1.f0(a930.G(t1xVar), null, null, new zz0((Object) t1xVar, continuation, (byte) 23), 3);
                } else if (q2wVar2.equals(n2wVar)) {
                    l3w l3wVar5 = ((u1x) g1sVar2.b.getValue()).b;
                    if (l3wVar5 instanceof k3w) {
                        do {
                            value6 = e6xVar3.getValue();
                        } while (!e6xVar3.k(value6, new u1x(((u1x) value6).a, k3w.b((k3w) l3wVar5, false, null, null, 191))));
                    }
                    ln1.f0((mr4) tntVar2.b, null, null, new myv(tntVar2, continuation, b2), 3);
                } else if (q2wVar2.equals(p2wVar)) {
                    l3w l3wVar6 = ((u1x) g1sVar2.b.getValue()).b;
                    if (l3wVar6 instanceof k3w) {
                        do {
                            value5 = e6xVar3.getValue();
                        } while (!e6xVar3.k(value5, new u1x(((u1x) value5).a, k3w.b((k3w) l3wVar6, false, null, null, 191))));
                    }
                } else if (q2wVar2 instanceof g2w) {
                    g2w g2wVar2 = (g2w) q2wVar2;
                    final vyv vyvVar2 = g2wVar2.a;
                    final int i2 = g2wVar2.b;
                    if (vyvVar2.equals(nyv.e) || vyvVar2.equals(qyv.e) || vyvVar2.equals(ryv.e) || vyvVar2.equals(uyv.e) || vyvVar2.equals(syv.e) || vyvVar2.equals(pyv.e)) {
                        t1xVar.C6(new Function1() { // from class: lf4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                byte b3 = b2;
                                vyv vyvVar3 = vyvVar2;
                                int i3 = i2;
                                k3w k3wVar2 = (k3w) obj2;
                                switch (b3) {
                                    case 0:
                                        k3wVar2.getClass();
                                        break;
                                    default:
                                        k3wVar2.getClass();
                                        break;
                                }
                                return k3w.b(k3wVar2, true, new fyv(i3, vyvVar3), null, 207);
                            }
                        });
                    } else if (!vyvVar2.equals(oyv.e) && !vyvVar2.equals(tyv.e)) {
                        k530.a();
                        return null;
                    }
                } else if (q2wVar2 instanceof h2w) {
                    h2w h2wVar2 = (h2w) q2wVar2;
                    fyv fyvVar2 = h2wVar2.a;
                    Bitmap bitmap2 = h2wVar2.b;
                    l3w l3wVar7 = ((u1x) g1sVar2.b.getValue()).b;
                    k3w k3wVar2 = l3wVar7 instanceof k3w ? (k3w) l3wVar7 : null;
                    if (Intrinsics.f(k3wVar2 != null ? k3wVar2.f : null, fyvVar2)) {
                        l3w l3wVar8 = ((u1x) g1sVar2.b.getValue()).b;
                        if (l3wVar8 instanceof k3w) {
                            do {
                                value4 = e6xVar3.getValue();
                            } while (!e6xVar3.k(value4, new u1x(((u1x) value4).a, k3w.b((k3w) l3wVar8, false, null, null, 223))));
                        }
                        t1xVar.h.q(fyvVar2.b, bitmap2, gyv.ParkStamp, true, new jxw(0, t1xVar, t1x.class, "onAssetShareFinished", "onAssetShareFinished()V", 0, (byte) 7));
                    }
                }
                return Unit.a;
            case 11:
                q2w q2wVar3 = (q2w) obj;
                q2wVar3.getClass();
                ok00 ok00Var = (ok00) this.receiver;
                e6x e6xVar4 = ok00Var.i;
                g1s g1sVar3 = ok00Var.j;
                if (q2wVar3.equals(o2wVar)) {
                    ln1.f0(a930.G(ok00Var), null, null, new nk00(ok00Var, continuation, objArr4 == true ? 1 : 0), 3);
                } else if (q2wVar3.equals(i2w.a)) {
                    Object value14 = g1sVar3.b.getValue();
                    value14.getClass();
                    ln1.f0(a930.G(ok00Var), null, null, new sey((Object) ok00Var, value14, continuation, (byte) 26), 3);
                } else if (q2wVar3 instanceof g2w) {
                    g2w g2wVar3 = (g2w) q2wVar3;
                    vyv vyvVar3 = g2wVar3.a;
                    int i3 = g2wVar3.b;
                    if (vyvVar3.equals(nyv.e) || vyvVar3.equals(qyv.e) || vyvVar3.equals(ryv.e) || vyvVar3.equals(uyv.e) || vyvVar3.equals(syv.e) || vyvVar3.equals(tyv.e)) {
                        do {
                            value11 = e6xVar4.getValue();
                            rk00Var5 = (rk00) value11;
                            rk00Var5.getClass();
                        } while (!e6xVar4.k(value11, qk00.a((qk00) rk00Var5, null, new fyv(i3, vyvVar3), true, null, null, 103)));
                    } else if (!vyvVar3.equals(oyv.e) && !vyvVar3.equals(pyv.e)) {
                        k530.a();
                        return null;
                    }
                } else if (q2wVar3 instanceof h2w) {
                    h2w h2wVar3 = (h2w) q2wVar3;
                    fyv fyvVar3 = h2wVar3.a;
                    Bitmap bitmap3 = h2wVar3.b;
                    Object value15 = g1sVar3.b.getValue();
                    value15.getClass();
                    qk00 qk00Var = (qk00) value15;
                    if (Intrinsics.f(qk00Var.d, fyvVar3)) {
                        t3w t3wVar = ((yj00) qk00Var.c.b.get(fyvVar3.a)).a;
                        if (t3wVar instanceof p3w) {
                            gyvVar = gyv.Link;
                        } else if (t3wVar instanceof q3w) {
                            gyvVar = gyv.PhotoStats;
                        } else if (t3wVar instanceof r3w) {
                            gyvVar = gyv.TransparentCard;
                        } else {
                            if (!(t3wVar instanceof s3w)) {
                                k530.a();
                                return null;
                            }
                            gyvVar = gyv.TransparentPolylineCard;
                        }
                        gyv gyvVar2 = gyvVar;
                        do {
                            value10 = e6xVar4.getValue();
                            rk00Var4 = (rk00) value10;
                            rk00Var4.getClass();
                        } while (!e6xVar4.k(value10, qk00.a((qk00) rk00Var4, null, null, false, null, null, 119)));
                        ln1.f0(a930.G(ok00Var), null, null, new fu((Object) fyvVar3, (Object) ok00Var, (Object) t3wVar, (Object) bitmap3, (Object) qk00Var, (Object) gyvVar2, (Continuation) null, (byte) 21), 3);
                    }
                } else if (q2wVar3 instanceof l2w) {
                    agy agyVar = new agy(((l2w) q2wVar3).a, HttpConstants.CR);
                    e6x e6xVar5 = ok00Var.i;
                    do {
                        value9 = e6xVar5.getValue();
                        rk00Var3 = (rk00) value9;
                        rk00Var3.getClass();
                    } while (!e6xVar5.k(value9, (rk00) agyVar.invoke((qk00) rk00Var3)));
                } else if (q2wVar3.equals(n2wVar)) {
                    do {
                        value8 = e6xVar4.getValue();
                        rk00Var2 = (rk00) value8;
                        rk00Var2.getClass();
                    } while (!e6xVar4.k(value8, qk00.a((qk00) rk00Var2, null, null, false, null, null, 95)));
                    ln1.f0(a930.G(ok00Var), null, null, new nk00(ok00Var, continuation, b2), 3);
                } else if (q2wVar3.equals(p2wVar)) {
                    do {
                        value7 = e6xVar4.getValue();
                        rk00Var = (rk00) value7;
                        rk00Var.getClass();
                    } while (!e6xVar4.k(value7, qk00.a((qk00) rk00Var, null, null, false, null, null, 95)));
                }
                return Unit.a;
            case 12:
                k0w k0wVar = (k0w) obj;
                k0wVar.getClass();
                ((p1w) this.receiver).K6(k0wVar);
                return Unit.a;
            case 13:
                uh4 uh4Var = (uh4) obj;
                uh4Var.getClass();
                ((azv) this.receiver).B(uh4Var);
                return Unit.a;
            case 14:
                ComponentName componentName = (ComponentName) obj;
                d4w d4wVar = (d4w) this.receiver;
                hz0 hz0Var = d4wVar.b;
                if (componentName == null || (packageName = componentName.getPackageName()) == null) {
                    packageName = "Unknown";
                }
                hz0Var.b(new lyv(packageName, null, null, null, d4wVar.c, 479));
                return Unit.a;
            case 15:
                String str4 = (String) obj;
                str4.getClass();
                z4w z4wVar = (z4w) this.receiver;
                z4wVar.getClass();
                e6x e6xVar6 = z4wVar.d;
                e6xVar6.getClass();
                e6xVar6.m(null, str4);
                return Unit.a;
            case 16:
                String str5 = (String) obj;
                str5.getClass();
                z4w z4wVar2 = (z4w) this.receiver;
                z4wVar2.getClass();
                z4wVar2.c.edit().remove(str5).apply();
                return Unit.a;
            case 17:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                ((p5w) this.receiver).getClass();
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                bitmapDecodeByteArray.getClass();
                return bitmapDecodeByteArray;
            case 18:
                byte[] bArr2 = (byte[]) obj;
                bArr2.getClass();
                ((p5w) this.receiver).getClass();
                Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                bitmapDecodeByteArray2.getClass();
                return bitmapDecodeByteArray2;
            case 19:
                q15 q15Var = (q15) obj;
                q15Var.getClass();
                la5 la5Var = (la5) this.receiver;
                la5Var.getClass();
                ln1.f0(a930.G(la5Var), null, null, new ia5(q15Var, la5Var, null), 3);
                return Unit.a;
            case 20:
                int i4 = ((h35) obj).a;
                jew jewVar = (jew) this.receiver;
                RecyclerView recyclerView = jewVar.b.w;
                recyclerView.post(new hm1(recyclerView, jewVar, i4, (byte) 5));
                return Unit.a;
            case 21:
                return Boolean.valueOf(((a64) this.receiver).a((b40) obj));
            case 22:
                long j = ((v30) obj).a;
                e6x e6xVar7 = ((tmw) this.receiver).l;
                do {
                    value12 = e6xVar7.getValue();
                    List<yiz> list = ((umw) value12).a;
                    arrayList = new ArrayList(jz4.q(10, list));
                    for (yiz yizVarA : list) {
                        if (v30.b(yizVarA.l, j)) {
                            yizVarA = yiz.a(yizVarA, !yizVarA.o, 4161535);
                        }
                        arrayList.add(yizVarA);
                    }
                } while (!e6xVar7.k(value12, new umw(arrayList)));
                return Unit.a;
            case 23:
                return Float.valueOf(((xyu) this.receiver).a(((Number) obj).floatValue()));
            case 24:
                return Float.valueOf(((xyu) this.receiver).a(((Number) obj).floatValue()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                long j2 = ((s30) obj).a;
                y0x y0xVar = (y0x) this.receiver;
                k0x k0xVarC6 = y0xVar.C6(j2);
                y0xVar.d.a.b(new zkp(String.valueOf(j2), Boolean.valueOf(k0xVarC6 != null ? k0xVarC6.e : false)));
                if (k0xVarC6 != null) {
                    lqw lqwVar = new lqw((Object) k0xVarC6, (byte) 2);
                    e6x e6xVar8 = y0xVar.e;
                    do {
                        value13 = e6xVar8.getValue();
                        r0xVar = (r0x) value13;
                        if (r0xVar instanceof q0x) {
                            r0xVar = (r0x) lqwVar.invoke(r0xVar);
                        }
                    } while (!e6xVar8.k(value13, r0xVar));
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                StartActivity startActivity = (StartActivity) this.receiver;
                int i5 = StartActivity.K1;
                startActivity.K(zBooleanValue);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Throwable th = (Throwable) obj;
                th.getClass();
                StartActivity startActivity2 = (StartActivity) this.receiver;
                int i6 = StartActivity.K1;
                startActivity2.R(th);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ua4 ua4Var = (ua4) obj;
                ua4Var.getClass();
                ((w1z) this.receiver).a(ua4Var);
                return Unit.a;
            default:
                hlx hlxVar = (hlx) obj;
                hlxVar.getClass();
                ((nmx) this.receiver).G6(hlxVar);
                return Unit.a;
        }
    }
}
