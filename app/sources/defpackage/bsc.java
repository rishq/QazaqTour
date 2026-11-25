package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.db.database.content.DatabaseContent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bsc {
    public final sr1 a;
    public final ho3 b;
    public final fn3 c;
    public final fsc d;
    public final i51 e;
    public final dc8 f;

    public bsc(DatabaseContent databaseContent, sr1 sr1Var, ho3 ho3Var, fn3 fn3Var, fsc fscVar, i51 i51Var) {
        databaseContent.getClass();
        this.a = sr1Var;
        this.b = ho3Var;
        this.c = fn3Var;
        this.d = fscVar;
        this.e = i51Var;
        this.f = databaseContent.z();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4, types: [y9a] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
    public final Serializable a(long j, yk6 yk6Var) {
        asc ascVar;
        sr1 sr1Var;
        Object obj;
        byte b;
        Object[] objArr;
        Object[] objArr2;
        long j2;
        String str;
        nfp nfpVar;
        ArrayList arrayList;
        ?? arrayList2;
        long j3 = j;
        if (yk6Var instanceof asc) {
            ascVar = (asc) yk6Var;
            int i = ascVar.n;
            if ((i & Level.ALL_INT) != 0) {
                ascVar.n = i - Level.ALL_INT;
            } else {
                ascVar = new asc(this, yk6Var);
            }
        } else {
            ascVar = new asc(this, yk6Var);
        }
        Object objM = ascVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ascVar.n;
        dc8 dc8Var = this.f;
        byte b2 = 2;
        byte b3 = 1;
        if (i2 == 0) {
            hzg.W(objM);
            dgd dgdVarF = mwr.F(dc8Var.a, false, new String[]{"table_join_park_to_trail"}, new ub8(j3, b2));
            ascVar.h = j3;
            ascVar.n = 1;
            objM = cn3.M(dgdVarF, ascVar);
            if (objM != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            j3 = ascVar.h;
            hzg.W(objM);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b = ascVar.k;
            j2 = ascVar.h;
            objArr = (List[]) ascVar.j;
            objArr2 = (List[]) ascVar.i;
            hzg.W(objM);
        }
        objArr[b] = objM;
        objArr2[5] = a.c(this.e.b(j2));
        return jz4.r(iz4.j(objArr2));
        List list = (List) objM;
        Object[] objArr3 = new List[6];
        List list2 = (List) khg.x0(dc8Var.a, true, false, new ub8(j3, b3));
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            sr1Var = this.a;
            if (!zHasNext) {
                break;
            }
            arrayList3.add(sr1Var.d(((ara) it.next()).e));
        }
        objArr3[0] = arrayList3;
        List list3 = (List) khg.x0(dc8Var.a, true, false, new ub8(j3, (byte) 3));
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list3));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(sr1Var.d(((xqa) it2.next()).c));
        }
        objArr3[1] = arrayList4;
        List list4 = list;
        ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(this.b.d(((Number) it3.next()).longValue()));
        }
        objArr3[2] = arrayList5;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, list4));
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            long jLongValue = ((Number) it4.next()).longValue();
            ydg ydgVar = rdg.a;
            ri1 ri1Var = ri1.a;
            Context context = this.c.b;
            ri1Var.getClass();
            arrayList6.add(c0f.C(jLongValue, rdg.a, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")));
        }
        objArr3[3] = arrayList6;
        ascVar.i = objArr3;
        ascVar.j = objArr3;
        ascVar.h = j3;
        ascVar.k = (byte) 4;
        ascVar.n = 2;
        fsc fscVar = this.d;
        uqa uqaVarJ = fscVar.b.z().J(j3);
        if (uqaVarJ == null || (str = uqaVarJ.f) == null || (nfpVar = (nfp) fscVar.a.fromJson(str, nfp.class)) == null) {
            obj = y9a.b;
        } else {
            List sections = nfpVar.getSections();
            if (sections != null) {
                ArrayList arrayList7 = new ArrayList();
                Iterator it5 = sections.iterator();
                while (it5.hasNext()) {
                    List trails = ((nfp.c) it5.next()).getTrails();
                    if (trails != null) {
                        arrayList2 = new ArrayList();
                        Iterator it6 = trails.iterator();
                        while (it6.hasNext()) {
                            nfp.c.e.a profilePhoto = ((nfp.c.e) it6.next()).getProfilePhoto();
                            String imgUrl = profilePhoto != null ? profilePhoto.getImgUrl() : null;
                            if (imgUrl != null) {
                                arrayList2.add(imgUrl);
                            }
                        }
                    } else {
                        arrayList2 = y9a.b;
                    }
                    oz4.w(arrayList7, (Iterable) arrayList2);
                }
                arrayList = arrayList7;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                obj = arrayList;
            } else {
                obj = y9a.b;
            }
        }
        if (obj != vo6Var) {
            long j4 = j3;
            b = 4;
            objM = obj;
            objArr = objArr3;
            objArr2 = objArr;
            j2 = j4;
            objArr[b] = objM;
            objArr2[5] = a.c(this.e.b(j2));
            return jz4.r(iz4.j(objArr2));
        }
        return vo6Var;
    }
}
