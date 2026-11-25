package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jmt {
    public final Context a;
    public final nxe b;

    public jmt(Context context, nxe nxeVar) {
        nxeVar.getClass();
        this.a = context;
        this.b = nxeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(vgt vgtVar, yk6 yk6Var) {
        gmt gmtVar;
        ArrayList arrayList;
        if (yk6Var instanceof gmt) {
            gmtVar = (gmt) yk6Var;
            int i = gmtVar.k;
            if ((i & Level.ALL_INT) != 0) {
                gmtVar.k = i - Level.ALL_INT;
            } else {
                gmtVar = new gmt(this, yk6Var);
            }
        } else {
            gmtVar = new gmt(this, yk6Var);
        }
        Object obj = gmtVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gmtVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            List list = vgtVar.p;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((rnp) it.next()).a);
            }
            gmtVar.h = arrayList2;
            gmtVar.k = 1;
            ArrayList arrayListY = ((ta2) this.b).Y();
            if (arrayListY == vo6Var) {
                return vo6Var;
            }
            obj = arrayListY;
            arrayList = arrayList2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = gmtVar.h;
            hzg.W(obj);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (arrayList.contains(((ggz) obj2).getUid())) {
                arrayList3.add(obj2);
            }
        }
        return CollectionsKt.b0(arrayList3, ", ", null, null, new fmt((byte) 0), 30);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(vgt vgtVar, yk6 yk6Var) {
        hmt hmtVar;
        if (yk6Var instanceof hmt) {
            hmtVar = (hmt) yk6Var;
            int i = hmtVar.k;
            if ((i & Level.ALL_INT) != 0) {
                hmtVar.k = i - Level.ALL_INT;
            } else {
                hmtVar = new hmt(this, yk6Var);
            }
        } else {
            hmtVar = new hmt(this, yk6Var);
        }
        Object objZ = hmtVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = hmtVar.k;
        if (i2 == 0) {
            hzg.W(objZ);
            hmtVar.h = vgtVar;
            hmtVar.k = 1;
            objZ = ((ta2) this.b).Z();
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vgtVar = hmtVar.h;
            hzg.W(objZ);
        }
        ArrayList<ggz> arrayListR = jz4.r(((Map) objZ).values());
        int iA = rjk.a(jz4.q(10, arrayListR));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (ggz ggzVar : arrayListR) {
            linkedHashMap.put(ggzVar.getUid(), ggzVar.getName());
        }
        List list = vgtVar.o;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) linkedHashMap.get(((iyr) it.next()).a);
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new p6y((String) it2.next()));
        }
        return isg.c0(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:213:0x058c  */
    /* JADX WARN: Code duplicated, block: B:215:0x0590  */
    /* JADX WARN: Code duplicated, block: B:217:0x0597  */
    /* JADX WARN: Code duplicated, block: B:224:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:229:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:237:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:241:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:243:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:246:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:249:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:250:0x0602  */
    /* JADX WARN: Code duplicated, block: B:252:0x0606  */
    /* JADX WARN: Code duplicated, block: B:253:0x060b  */
    /* JADX WARN: Code duplicated, block: B:255:0x060f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0612  */
    /* JADX WARN: Code duplicated, block: B:258:0x0616  */
    /* JADX WARN: Code duplicated, block: B:259:0x0619  */
    /* JADX WARN: Code duplicated, block: B:262:0x0622  */
    /* JADX WARN: Code duplicated, block: B:264:0x0631  */
    /* JADX WARN: Code duplicated, block: B:267:0x063d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0640  */
    /* JADX WARN: Code duplicated, block: B:270:0x0644  */
    /* JADX WARN: Code duplicated, block: B:271:0x0647  */
    /* JADX WARN: Code duplicated, block: B:273:0x064b  */
    /* JADX WARN: Code duplicated, block: B:274:0x064e  */
    /* JADX WARN: Code duplicated, block: B:276:0x0652  */
    /* JADX WARN: Code duplicated, block: B:277:0x0655  */
    /* JADX WARN: Code duplicated, block: B:78:0x0219  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object c(vgt vgtVar, long j, Long l, Long l2, j4h j4hVar, ert ertVar, boolean z, wf9 wf9Var, boolean z2, ckt cktVar, yk6 yk6Var) {
        imt imtVar;
        String string;
        String str;
        rrt rrtVar;
        ylt yltVar;
        xlt xltVar;
        Float fValueOf;
        String strValueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        String language;
        int i;
        boolean z3;
        Object obj;
        boolean z4;
        int i2;
        ylt yltVar2;
        int i3;
        int i4;
        boolean z5;
        int i5;
        String str6;
        wkt wktVar;
        long j2;
        tfg tfgVar;
        boolean z6;
        Object obj2;
        String str7;
        String str8;
        ArrayList arrayList;
        vgt vgtVar2;
        xlt xltVar2;
        String str9;
        Long l3;
        Long l4;
        String str10;
        crt crtVar;
        Object next;
        String str11;
        int i6;
        String str12;
        vgt vgtVar3;
        wkt wktVar2;
        xlt xltVar3;
        String str13;
        Float f;
        tfg tfgVar2;
        tfg tfgVar3;
        long j3;
        String str14;
        String str15;
        String str16;
        int i7;
        boolean z7;
        ylt yltVar3;
        boolean z8;
        boolean z9;
        int i8;
        int i9;
        vq10 vq10Var;
        Integer num;
        boolean z10;
        String string2;
        String str17;
        jet jetVar;
        String str18;
        boolean z11;
        long jLongValue;
        long jLongValue2;
        long j4;
        mb20 mb20Var;
        z62 z62Var;
        long j5;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        String str19;
        Context context;
        if (yk6Var instanceof imt) {
            imtVar = (imt) yk6Var;
            int i10 = imtVar.H;
            if ((i10 & Level.ALL_INT) != 0) {
                imtVar.H = i10 - Level.ALL_INT;
            } else {
                imtVar = new imt(this, yk6Var);
            }
        } else {
            imtVar = new imt(this, yk6Var);
        }
        Object obj3 = imtVar.F;
        Object obj4 = vo6.COROUTINE_SUSPENDED;
        int i11 = imtVar.H;
        Context context2 = this.a;
        String str20 = "";
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = imtVar.E;
                int i13 = imtVar.D;
                boolean z16 = imtVar.A;
                int i14 = imtVar.C;
                boolean z17 = imtVar.z;
                int i15 = imtVar.B;
                boolean z18 = imtVar.y;
                boolean z19 = imtVar.x;
                long j6 = imtVar.w;
                wkt wktVar3 = imtVar.u;
                tfg tfgVar4 = imtVar.t;
                String str21 = imtVar.s;
                String str22 = imtVar.r;
                String str23 = imtVar.q;
                String str24 = imtVar.p;
                Float f2 = imtVar.o;
                String str25 = imtVar.n;
                xlt xltVar4 = imtVar.m;
                ylt yltVar4 = imtVar.l;
                ArrayList arrayList2 = imtVar.k;
                Long l5 = imtVar.j;
                Long l6 = imtVar.i;
                vgt vgtVar4 = imtVar.h;
                hzg.W(obj3);
                z6 = z19;
                yltVar2 = yltVar4;
                i4 = i13;
                z5 = z16;
                i2 = i14;
                z4 = z17;
                i5 = i15;
                obj2 = obj3;
                obj = obj4;
                j2 = j6;
                wktVar = wktVar3;
                l4 = l5;
                l3 = l6;
                tfgVar = tfgVar4;
                str8 = str22;
                str9 = str23;
                fValueOf = f2;
                str7 = str25;
                xltVar2 = xltVar4;
                vgtVar2 = vgtVar4;
                z3 = z18;
                str = "";
                arrayList = arrayList2;
                i3 = i12;
                str6 = str21;
                strValueOf = str24;
            } else {
                if (i11 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i16 = imtVar.E;
                i8 = imtVar.D;
                boolean z20 = imtVar.A;
                int i17 = imtVar.C;
                boolean z21 = imtVar.z;
                i7 = imtVar.B;
                boolean z22 = imtVar.x;
                j3 = imtVar.w;
                tfg tfgVar5 = imtVar.v;
                wkt wktVar4 = imtVar.u;
                tfg tfgVar6 = imtVar.t;
                String str26 = imtVar.s;
                String str27 = imtVar.r;
                String str28 = imtVar.q;
                String str29 = imtVar.p;
                Float f3 = imtVar.o;
                String str30 = imtVar.n;
                xlt xltVar5 = imtVar.m;
                ylt yltVar5 = imtVar.l;
                Long l7 = imtVar.j;
                Long l8 = imtVar.i;
                vgtVar3 = imtVar.h;
                hzg.W(obj3);
                str12 = str26;
                str14 = str27;
                str16 = str28;
                str15 = str29;
                f = f3;
                str13 = str30;
                xltVar3 = xltVar5;
                yltVar3 = yltVar5;
                z9 = z20;
                i6 = i17;
                z8 = z21;
                z7 = z22;
                tfgVar2 = tfgVar5;
                wktVar2 = wktVar4;
                tfgVar3 = tfgVar6;
                context2 = context2;
                str = "";
                l4 = l7;
                l3 = l8;
                i9 = i16;
            }
            String str31 = (String) obj3;
            List list = vgtVar3.j;
            vq10Var = vgtVar3.m;
            String strB0 = CollectionsKt.b0(list, ", ", null, null, new ais((byte) 29), 30);
            num = vgtVar3.r;
            if (num == null) {
                z10 = true;
                if (num.intValue() == 1) {
                    string2 = context2.getString(R.string.trail_difficulty_easy);
                }
                str17 = string2;
                str17.getClass();
                jetVar = vgtVar3.i;
                if (jetVar != null || (str19 = jetVar.a) == null) {
                    str18 = str;
                } else {
                    str18 = str19;
                }
                if (vq10Var == null && j3 == vq10Var.a) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (l4 != null) {
                    jLongValue = l4.longValue();
                } else {
                    jLongValue = 0;
                }
                if (l3 != null) {
                    jLongValue2 = l3.longValue();
                } else {
                    jLongValue2 = 0;
                }
                if (vq10Var != null) {
                    j4 = vq10Var.a;
                } else {
                    j4 = 0;
                }
                if (vq10Var != null) {
                    mb20Var = vq10Var.e;
                } else {
                    mb20Var = null;
                }
                long j7 = vgtVar3.a;
                z62Var = vgtVar3.l;
                long j8 = j4;
                if (z62Var != null) {
                    j5 = z62Var.a;
                } else {
                    j5 = 0;
                }
                cot cotVar = new cot(jLongValue, jLongValue2, j8, mb20Var, j7, j5);
                if (i7 != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (i6 != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (i8 != 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (i9 != 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                return new ykt(z12, xltVar3, str13, f, str15, str16, str14, str12, tfgVar3, wktVar2, z8, z13, z9, z14, z15, tfgVar2, str31, strB0, str17, str18, z11, cotVar, z7, yltVar3);
            }
            z10 = true;
            context = context2;
            if (num != null && num.intValue() == 3) {
                string2 = context.getString(R.string.trail_difficulty_medium);
            } else {
                if (num != null || num.intValue() != 5) {
                    if (num != null && num.intValue() == 7) {
                        string2 = context.getString(R.string.trail_difficulty_strenuous);
                    } else {
                        str17 = str;
                    }
                    str17.getClass();
                    jetVar = vgtVar3.i;
                    if (jetVar != null) {
                        str18 = str;
                    } else {
                        str18 = str;
                    }
                    if (vq10Var == null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (l4 != null) {
                        jLongValue = l4.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (l3 != null) {
                        jLongValue2 = l3.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    if (vq10Var != null) {
                        j4 = vq10Var.a;
                    } else {
                        j4 = 0;
                    }
                    if (vq10Var != null) {
                        mb20Var = vq10Var.e;
                    } else {
                        mb20Var = null;
                    }
                    long j9 = vgtVar3.a;
                    z62Var = vgtVar3.l;
                    long j10 = j4;
                    if (z62Var != null) {
                        j5 = z62Var.a;
                    } else {
                        j5 = 0;
                    }
                    cot cotVar2 = new cot(jLongValue, jLongValue2, j10, mb20Var, j9, j5);
                    if (i7 != 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (i6 != 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (i8 != 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (i9 != 0) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    return new ykt(z12, xltVar3, str13, f, str15, str16, str14, str12, tfgVar3, wktVar2, z8, z13, z9, z14, z15, tfgVar2, str31, strB0, str17, str18, z11, cotVar2, z7, yltVar3);
                }
                string2 = context.getString(R.string.trail_difficulty_hard);
            }
            str17 = string2;
            str17.getClass();
            jetVar = vgtVar3.i;
            if (jetVar != null) {
                str18 = str;
            } else {
                str18 = str;
            }
            if (vq10Var == null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (l4 != null) {
                jLongValue = l4.longValue();
            } else {
                jLongValue = 0;
            }
            if (l3 != null) {
                jLongValue2 = l3.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (vq10Var != null) {
                j4 = vq10Var.a;
            } else {
                j4 = 0;
            }
            if (vq10Var != null) {
                mb20Var = vq10Var.e;
            } else {
                mb20Var = null;
            }
            long j11 = vgtVar3.a;
            z62Var = vgtVar3.l;
            long j12 = j4;
            if (z62Var != null) {
                j5 = z62Var.a;
            } else {
                j5 = 0;
            }
            cot cotVar3 = new cot(jLongValue, jLongValue2, j12, mb20Var, j11, j5);
            if (i7 != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (i6 != 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (i8 != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (i9 != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            return new ykt(z12, xltVar3, str13, f, str15, str16, str14, str12, tfgVar3, wktVar2, z8, z13, z9, z14, z15, tfgVar2, str31, strB0, str17, str18, z11, cotVar3, z7, yltVar3);
        }
        hzg.W(obj3);
        vgtVar.getClass();
        boolean z23 = vgtVar.s;
        String str32 = vgtVar.d;
        List list2 = vgtVar.k;
        vq10 vq10Var2 = vgtVar.m;
        z62 z62Var2 = vgtVar.l;
        boolean z24 = (z62Var2 != null ? z62Var2.d : null) == vh6.PUBLIC;
        boolean z25 = (z62Var2 != null ? Long.valueOf(z62Var2.a) : null) != null && (z62Var2 == null || z62Var2.a != 0);
        if (z24 && z25) {
            string = context2.getString(R.string.user_track_view);
            string.getClass();
        } else {
            string = "";
        }
        List list3 = vgtVar.q;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            Iterator it2 = it;
            uf9 uf9Var = (uf9) it.next();
            Object obj5 = obj4;
            String str33 = str20;
            Iterator it3 = wf9Var.b.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                Iterator it4 = it3;
                if (Intrinsics.f(((vf9) next).b, uf9Var.a)) {
                    break;
                }
                it3 = it4;
            }
            vf9 vf9Var = (vf9) next;
            p6y p6yVar = (vf9Var == null || (str11 = vf9Var.a) == null) ? null : new p6y(str11);
            if (p6yVar != null) {
                arrayList3.add(p6yVar);
            }
            str20 = str33;
            it = it2;
            obj4 = obj5;
        }
        Object obj6 = obj4;
        str = str20;
        if (cktVar == null || (rrtVar = cktVar.a) == null) {
            rrtVar = vgtVar.u;
        }
        if (rrtVar == null) {
            yltVar = null;
        } else {
            if (!z2 || !z) {
                rrtVar = null;
            }
            if (rrtVar != null) {
                yltVar = new ylt(rrtVar.a, rrtVar.b, cktVar != null && cktVar.b);
            } else {
                yltVar = null;
            }
        }
        boolean zShouldShowStatus = (ertVar == null || (crtVar = ertVar.c) == null) ? false : crtVar.shouldShowStatus();
        if (ertVar != null) {
            boolean z26 = ertVar.b;
            Integer num2 = ertVar.e;
            Integer num3 = ertVar.d;
            xltVar = new xlt(num3 != null ? new bpy(num3.intValue()) : null, num2, z26);
        } else {
            xltVar = new xlt(null, null, false);
        }
        String str34 = vq10Var2 != null ? vq10Var2.c : str;
        String str35 = vq10Var2 != null ? vq10Var2.d : str;
        String strB = vq10Var2 != null ? vq10Var2.b : str;
        if (!StringsKt.T(str34) && !StringsKt.T(str35)) {
            strB = d6e.B(str34, ServerSentEventKt.SPACE, str35);
        } else if (StringsKt.T(strB)) {
            strB = str;
        }
        int i18 = vgtVar.h;
        fValueOf = i18 == 0 ? null : Float.valueOf(i18);
        strValueOf = String.valueOf(mri.Q(context2, vgtVar.n.a));
        if (vq10Var2 != null) {
            long j13 = vq10Var2.a;
            ri1.a.getClass();
            str2 = new oeg(ri1.a(context2), d6e.j(j13, "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
        } else {
            str2 = str;
        }
        dot dotVar = (dot) CollectionsKt.firstOrNull(list2);
        String strValueOf2 = (dotVar == null || (str10 = dotVar.e) == null) ? str : String.valueOf(mri.Q(context2, str10));
        jet jetVar2 = vgtVar.i;
        if (jetVar2 == null || (str3 = jetVar2.a) == null) {
            str3 = str;
        }
        List listC = a.c(str3);
        List list4 = vgtVar.j;
        boolean z27 = zShouldShowStatus;
        String str36 = strValueOf2;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
        Iterator it5 = list4.iterator();
        while (it5.hasNext()) {
            arrayList4.add(((rzn) it5.next()).a);
        }
        ArrayList arrayListS0 = CollectionsKt.s0(listC, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj7 : arrayListS0) {
            if (!StringsKt.T((String) obj7)) {
                arrayList5.add(obj7);
            }
        }
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            arrayList6.add(new p6y((String) it6.next()));
        }
        tfg tfgVarC0 = isg.c0(arrayList6);
        g4h g4hVar = g4h.a;
        if (Intrinsics.f(j4hVar, g4hVar) || (j4hVar instanceof h4h)) {
            str4 = str32;
        } else {
            if (!(j4hVar instanceof i4h)) {
                k530.a();
                return null;
            }
            str4 = ((i4h) j4hVar).a;
        }
        if (Intrinsics.f(j4hVar, g4hVar) || (j4hVar instanceof h4h)) {
            str5 = vgtVar.f;
        } else {
            if (!(j4hVar instanceof i4h)) {
                k530.a();
                return null;
            }
            str5 = ((i4h) j4hVar).a;
        }
        String str37 = str5;
        boolean z28 = j4hVar instanceof g4h;
        String str38 = vgtVar.c;
        if (StringsKt.T(str38)) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            language = locale.getLanguage();
            language.getClass();
        } else {
            language = Locale.forLanguageTag(str38).getLanguage();
            language.getClass();
        }
        Locale locale2 = Locale.getDefault();
        locale2.getClass();
        boolean z29 = (StringsKt.T(str32) || language.equals(locale2.getLanguage())) ? false : true;
        if (Intrinsics.f(j4hVar, g4hVar) || (j4hVar instanceof h4h)) {
            i = R.drawable.ic_denali_translation;
        } else {
            if (!(j4hVar instanceof i4h)) {
                k530.a();
                return null;
            }
            i = R.drawable.ic_denali_translation_subtle;
        }
        wkt wktVar5 = new wkt(str4, str37, null, z29, z28, i);
        boolean z30 = !StringsKt.T(vgtVar.b) && z23 == 0;
        int i19 = !z28 ? 1 : 0;
        dot dotVar2 = (dot) CollectionsKt.firstOrNull(list2);
        String str39 = dotVar2 != null ? dotVar2.b : null;
        int i20 = ((str39 == null || StringsKt.T(str39)) ? 1 : 0) ^ 1;
        int i21 = !StringsKt.T(string) ? 1 : 0;
        imtVar.h = vgtVar;
        imtVar.i = l;
        imtVar.j = l2;
        imtVar.k = arrayList3;
        imtVar.l = yltVar;
        imtVar.m = xltVar;
        imtVar.n = strB;
        imtVar.o = fValueOf;
        imtVar.p = strValueOf;
        imtVar.q = str2;
        imtVar.r = string;
        imtVar.s = str36;
        imtVar.t = tfgVarC0;
        imtVar.u = wktVar5;
        imtVar.w = j;
        imtVar.x = z;
        imtVar.y = z2;
        imtVar.B = z27 ? 1 : 0;
        imtVar.z = z30;
        imtVar.C = i19;
        imtVar.A = z23;
        imtVar.D = i20;
        imtVar.E = i21;
        imtVar.H = 1;
        Object objB = b(vgtVar, imtVar);
        if (objB == obj6) {
            return obj6;
        }
        z3 = z2;
        obj = obj6;
        z4 = z30;
        i2 = i19;
        yltVar2 = yltVar;
        i3 = i21;
        i4 = i20;
        z5 = z23;
        i5 = z27 ? 1 : 0;
        str6 = str36;
        wktVar = wktVar5;
        j2 = j;
        tfgVar = tfgVarC0;
        z6 = z;
        obj2 = objB;
        str7 = strB;
        str8 = string;
        arrayList = arrayList3;
        vgtVar2 = vgtVar;
        xltVar2 = xltVar;
        str9 = str2;
        l3 = l;
        l4 = l2;
        tfg tfgVarC1 = isg.c0(CollectionsKt.s0((Collection) obj2, arrayList));
        imtVar.h = vgtVar2;
        imtVar.i = l3;
        imtVar.j = l4;
        imtVar.k = null;
        imtVar.l = yltVar2;
        imtVar.m = xltVar2;
        imtVar.n = str7;
        imtVar.o = fValueOf;
        imtVar.p = strValueOf;
        imtVar.q = str9;
        imtVar.r = str8;
        imtVar.s = str6;
        imtVar.t = tfgVar;
        imtVar.u = wktVar;
        imtVar.v = tfgVarC1;
        String str40 = str9;
        long j14 = j2;
        imtVar.w = j14;
        ylt yltVar6 = yltVar2;
        imtVar.x = z6;
        imtVar.y = z3;
        int i22 = i5;
        imtVar.B = i22 == true ? 1 : 0;
        boolean z31 = z4;
        imtVar.z = z31;
        int i23 = i2;
        imtVar.C = i23;
        i6 = i23;
        boolean z32 = z5;
        imtVar.A = z32;
        int i24 = i4;
        imtVar.D = i24;
        imtVar.E = i3;
        imtVar.H = 2;
        Object objA = a(vgtVar2, imtVar);
        Object obj8 = obj;
        if (objA == obj8) {
            return obj8;
        }
        str12 = str6;
        vgtVar3 = vgtVar2;
        wktVar2 = wktVar;
        xltVar3 = xltVar2;
        str13 = str7;
        f = fValueOf;
        tfgVar2 = tfgVarC1;
        tfgVar3 = tfgVar;
        j3 = j14;
        str14 = str8;
        str15 = strValueOf;
        str16 = str40;
        i7 = i22 == true ? 1 : 0;
        z7 = z6;
        yltVar3 = yltVar6;
        z8 = z31;
        z9 = z32;
        i8 = i24;
        obj3 = objA;
        i9 = i3;
        String str310 = (String) obj3;
        List list5 = vgtVar3.j;
        vq10Var = vgtVar3.m;
        String strB1 = CollectionsKt.b0(list5, ", ", null, null, new ais((byte) 29), 30);
        num = vgtVar3.r;
        if (num == null) {
            z10 = true;
            if (num.intValue() == 1) {
                string2 = context2.getString(R.string.trail_difficulty_easy);
            }
            str17 = string2;
            str17.getClass();
            jetVar = vgtVar3.i;
            if (jetVar != null) {
                str18 = str;
            } else {
                str18 = str;
            }
            if (vq10Var == null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (l4 != null) {
                jLongValue = l4.longValue();
            } else {
                jLongValue = 0;
            }
            if (l3 != null) {
                jLongValue2 = l3.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (vq10Var != null) {
                j4 = vq10Var.a;
            } else {
                j4 = 0;
            }
            if (vq10Var != null) {
                mb20Var = vq10Var.e;
            } else {
                mb20Var = null;
            }
            long j15 = vgtVar3.a;
            z62Var = vgtVar3.l;
            long j16 = j4;
            if (z62Var != null) {
                j5 = z62Var.a;
            } else {
                j5 = 0;
            }
            cot cotVar4 = new cot(jLongValue, jLongValue2, j16, mb20Var, j15, j5);
            if (i7 != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (i6 != 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (i8 != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (i9 != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            return new ykt(z12, xltVar3, str13, f, str15, str16, str14, str12, tfgVar3, wktVar2, z8, z13, z9, z14, z15, tfgVar2, str310, strB1, str17, str18, z11, cotVar4, z7, yltVar3);
        }
        z10 = true;
        context = context2;
        if (num != null) {
            string2 = context.getString(R.string.trail_difficulty_medium);
            str17 = string2;
        } else if (num != null) {
            if (num != null) {
                string2 = context.getString(R.string.trail_difficulty_strenuous);
                str17 = string2;
            }
            str17 = str;
        } else {
            string2 = context.getString(R.string.trail_difficulty_hard);
            str17 = string2;
        }
        str17.getClass();
        jetVar = vgtVar3.i;
        if (jetVar != null) {
            str18 = str;
        } else {
            str18 = str;
        }
        if (vq10Var == null) {
            z11 = false;
        } else {
            z11 = false;
        }
        if (l4 != null) {
            jLongValue = l4.longValue();
        } else {
            jLongValue = 0;
        }
        if (l3 != null) {
            jLongValue2 = l3.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (vq10Var != null) {
            j4 = vq10Var.a;
        } else {
            j4 = 0;
        }
        if (vq10Var != null) {
            mb20Var = vq10Var.e;
        } else {
            mb20Var = null;
        }
        long j17 = vgtVar3.a;
        z62Var = vgtVar3.l;
        long j18 = j4;
        if (z62Var != null) {
            j5 = z62Var.a;
        } else {
            j5 = 0;
        }
        cot cotVar5 = new cot(jLongValue, jLongValue2, j18, mb20Var, j17, j5);
        if (i7 != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (i6 != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (i8 != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (i9 != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        return new ykt(z12, xltVar3, str13, f, str15, str16, str14, str12, tfgVar3, wktVar2, z8, z13, z9, z14, z15, tfgVar2, str310, strB1, str17, str18, z11, cotVar5, z7, yltVar3);
    }
}
