package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.AudioDeviceInfo;
import android.media.ImageReader;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import ch.qos.logback.classic.Level;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ps00 {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public ps00(bvt bvtVar, HashMap map, HashMap map2, String[] strArr, boolean z, xef xefVar) {
        String lowerCase;
        this.b = bvtVar;
        this.c = map;
        this.d = map2;
        this.a = z;
        this.e = xefVar;
        this.j = new AtomicBoolean(false);
        this.k = new bk((byte) 25);
        this.f = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ((LinkedHashMap) this.f).put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) ((HashMap) this.c).get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.g = strArr2;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (((LinkedHashMap) this.f).containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f;
                linkedHashMap.put(lowerCase4, sjk.c(lowerCase3, linkedHashMap));
            }
        }
        this.h = new kzn(((String[]) this.g).length);
        this.i = new v9d(((String[]) this.g).length);
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i == 1) {
            objArr[1] = "setOwner";
        } else if (i == 2) {
            objArr[1] = "setOriginal";
        } else if (i == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i == 5) {
            objArr[1] = "setReturnType";
        } else if (i == 7) {
            objArr[1] = "setModality";
        } else if (i == 9) {
            objArr[1] = "setVisibility";
        } else if (i == 11) {
            objArr[1] = "setKind";
        } else if (i == 19) {
            objArr[1] = "setName";
        } else if (i == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i == 16) {
            objArr[1] = "setSubstitution";
        } else if (i != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 5 && i != 7 && i != 9 && i != 11 && i != 19 && i != 13 && i != 14 && i != 16 && i != 17) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static sj0 y(nqg nqgVar) {
        if (nqgVar instanceof iqg) {
            return sj0.HeaderContent;
        }
        if (nqgVar instanceof eqg) {
            return ((eqg) nqgVar).d != null ? sj0.Media : sj0.Content;
        }
        if (nqgVar.equals(fqg.a)) {
            return sj0.Divider;
        }
        if (nqgVar instanceof mqg) {
            return sj0.TrailList;
        }
        if (nqgVar instanceof hqg) {
            return sj0.Content;
        }
        if (nqgVar instanceof jqg) {
            return sj0.Unknown;
        }
        if (nqgVar instanceof lqg) {
            return sj0.Unknown;
        }
        if (nqgVar instanceof kqg) {
            return sj0.Unknown;
        }
        k530.a();
        return null;
    }

    public Pair A(String[] strArr) {
        strArr.getClass();
        ptv ptvVar = new ptv();
        for (String str : strArr) {
            HashMap map = (HashMap) this.d;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) map.get(lowerCase);
            if (set != null) {
                ptvVar.addAll(set);
            } else {
                ptvVar.add(str);
            }
        }
        String[] strArr2 = (String[]) luv.a(ptvVar).toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr2[i];
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) linkedHashMap.get(lowerCase2);
            if (num == null) {
                k530.l("There is no table with name ".concat(str2));
                return null;
            }
            iArr[i] = num.intValue();
        }
        return new Pair(strArr2, iArr);
    }

    public fkr b() {
        awh awhVar;
        awh awhVar2;
        hkr hkrVar;
        rkr rkrVar;
        Function0 function0;
        awh awhVar3;
        awh awhVar4;
        fkr fkrVar = (fkr) this.k;
        fkr fkrVarT0 = fkrVar.t0((eh8) this.b, (i6l) this.c, (zt8) this.d, (ekr) this.e, (ew3) this.f, (ckl) this.i);
        List typeParameters = fkrVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        m410 m410VarR0 = keh.r0(typeParameters, (i410) this.g, fkrVarT0, arrayList);
        vmh vmhVar = (vmh) this.j;
        vmh vmhVarH = m410VarR0.h(vmhVar, sc20.OUT_VARIANCE);
        if (vmhVarH != null) {
            sc20 sc20Var = sc20.IN_VARIANCE;
            vmh vmhVarH2 = m410VarR0.h(vmhVar, sc20Var);
            if (vmhVarH2 != null) {
                fkrVarT0.x0(vmhVarH2);
            }
            e3s e3sVar = (e3s) this.h;
            if (e3sVar != null) {
                awh awhVarE = ((awh) e3sVar).e(m410VarR0);
                if (awhVarE != null) {
                    awhVar = awhVarE;
                }
            } else {
                awhVar = null;
            }
            e3s e3sVar2 = fkrVar.w;
            if (e3sVar2 != null) {
                awh awhVar5 = (awh) e3sVar2;
                vmh vmhVarH3 = m410VarR0.h(awhVar5.getType(), sc20Var);
                if (vmhVarH3 == null) {
                    awhVar4 = null;
                } else {
                    awhVar5.getValue();
                    awhVar4 = new awh(fkrVarT0, new s5c(fkrVarT0, vmhVarH3), awhVar5.getAnnotations());
                }
                awhVar2 = awhVar4;
            } else {
                awhVar2 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = fkrVar.u.iterator();
            while (it.hasNext()) {
                awh awhVar6 = (awh) ((e3s) it.next());
                vmh vmhVarH4 = m410VarR0.h(awhVar6.getType(), sc20.IN_VARIANCE);
                if (vmhVarH4 == null) {
                    awhVar3 = null;
                } else {
                    ckl cklVarV1 = ((vi6) awhVar6.getValue()).V1();
                    awhVar6.getValue();
                    awhVar3 = new awh(fkrVarT0, new vi6(fkrVarT0, vmhVarH4, cklVarV1), awhVar6.getAnnotations());
                }
                if (awhVar3 != null) {
                    arrayList2.add(awhVar3);
                }
            }
            fkrVarT0.y0(vmhVarH, arrayList, awhVar, awhVar2, arrayList2);
            hkr hkrVar2 = fkrVar.y;
            pk5 pk5Var = ysw.P0;
            if (hkrVar2 == null) {
                hkrVar = null;
            } else {
                zg1 annotations = hkrVar2.getAnnotations();
                i6l i6lVar = (i6l) this.c;
                zt8 visibility = fkrVar.y.getVisibility();
                if (((ew3) this.f) == ew3.FAKE_OVERRIDE && a79.e(a79.g(visibility.a.c()))) {
                    visibility = a79.h;
                }
                zt8 zt8Var = visibility;
                hkr hkrVar3 = fkrVar.y;
                boolean z = hkrVar3.g;
                boolean z2 = hkrVar3.h;
                boolean z3 = hkrVar3.k;
                ew3 ew3Var = (ew3) this.f;
                ekr ekrVar = (ekr) this.e;
                hkrVar = new hkr(fkrVarT0, annotations, i6lVar, zt8Var, z, z2, z3, ew3Var, ekrVar == null ? null : ekrVar.getGetter(), pk5Var);
            }
            if (hkrVar != null) {
                hkr hkrVar4 = fkrVar.y;
                vmh vmhVar2 = hkrVar4.o;
                hkrVar.n = fkr.u0(m410VarR0, hkrVar4);
                hkrVar.x0(vmhVar2 != null ? m410VarR0.h(vmhVar2, sc20.OUT_VARIANCE) : null);
            }
            rkr rkrVar2 = fkrVar.z;
            if (rkrVar2 == null) {
                rkrVar = null;
            } else {
                zg1 annotations2 = rkrVar2.getAnnotations();
                i6l i6lVar2 = (i6l) this.c;
                zt8 visibility2 = fkrVar.z.getVisibility();
                if (((ew3) this.f) == ew3.FAKE_OVERRIDE && a79.e(a79.g(visibility2.a.c()))) {
                    visibility2 = a79.h;
                }
                zt8 zt8Var2 = visibility2;
                rkr rkrVar3 = fkrVar.z;
                boolean z4 = rkrVar3.g;
                boolean z5 = rkrVar3.h;
                boolean z6 = rkrVar3.k;
                ew3 ew3Var2 = (ew3) this.f;
                ekr ekrVar2 = (ekr) this.e;
                rkrVar = new rkr(fkrVarT0, annotations2, i6lVar2, zt8Var2, z4, z5, z6, ew3Var2, ekrVar2 == null ? null : ekrVar2.getSetter(), pk5Var);
            }
            if (rkrVar != null) {
                List listU0 = s4e.u0(rkrVar, fkrVar.z.x(), m410VarR0, false, false, null);
                if (listU0 == null) {
                    listU0 = Collections.singletonList(rkr.w0(rkrVar, y69.e((eh8) this.b).o(), ((lc20) fkrVar.z.x().get(0)).getAnnotations()));
                }
                if (listU0.size() != 1) {
                    ea20.q();
                    return null;
                }
                rkrVar.n = fkr.u0(m410VarR0, fkrVar.z);
                rkrVar.y0((lc20) listU0.get(0));
            }
            fvc fvcVar = fkrVar.A;
            fvc fvcVar2 = fvcVar == null ? null : new fvc(fvcVar.getAnnotations(), fkrVarT0);
            fvc fvcVar3 = fkrVar.B;
            fkrVarT0.v0(hkrVar, rkrVar, fvcVar2, fvcVar3 == null ? null : new fvc(fvcVar3.getAnnotations(), fkrVarT0));
            if (this.a) {
                cnw cnwVarF = cnw.f();
                Iterator it2 = fkrVar.i().iterator();
                while (it2.hasNext()) {
                    cnwVarF.add(((ekr) it2.next()).e(m410VarR0));
                }
                fkrVarT0.m = cnwVarF;
            }
            if (fkrVar.isConst() && (function0 = fkrVar.j) != null) {
                fkrVarT0.w0(fkrVar.i, function0);
            }
            return fkrVarT0;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object c(hvq hvqVar, yk6 yk6Var) {
        fs00 fs00Var;
        if (yk6Var instanceof fs00) {
            fs00Var = (fs00) yk6Var;
            int i = fs00Var.k;
            if ((i & Level.ALL_INT) != 0) {
                fs00Var.k = i - Level.ALL_INT;
            } else {
                fs00Var = new fs00(this, yk6Var);
            }
        } else {
            fs00Var = new fs00(this, yk6Var);
        }
        Object objB = fs00Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fs00Var.k;
        if (i2 == 0) {
            hzg.W(objB);
            gl00 gl00Var = new gl00((byte) 5);
            fs00Var.h = hvqVar;
            fs00Var.k = 1;
            objB = hvqVar.b("SELECT * FROM room_table_modification_log WHERE invalidated = 1", gl00Var, fs00Var);
            if (objB != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) fs00Var.h;
            hzg.W(objB);
            return set;
        }
        hvqVar = (hvq) fs00Var.h;
        hzg.W(objB);
        Set set2 = (Set) objB;
        if (!set2.isEmpty()) {
            fs00Var.h = set2;
            fs00Var.k = 2;
            if (t2j.P(hvqVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", fs00Var) == vo6Var) {
                return vo6Var;
            }
        }
        return set2;
    }

    public void d(ofu ofuVar) {
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("PRAGMA query_only");
        try {
            ufuVarI1.g1();
            boolean zC0 = ufuVarI1.C0();
            sm30.p(ufuVarI1, null);
            if (zC0) {
                return;
            }
            p2j.K(ofuVar, "PRAGMA temp_store = MEMORY");
            p2j.K(ofuVar, "PRAGMA recursive_triggers = 1");
            p2j.K(ofuVar, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.a) {
                p2j.K(ofuVar, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                p2j.K(ofuVar, c.q("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false));
            }
            kzn kznVar = (kzn) this.h;
            ReentrantLock reentrantLock = kznVar.a;
            reentrantLock.lock();
            try {
                kznVar.d = true;
                Unit unit = Unit.a;
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public cgu e(String[] strArr, int[] iArr, boolean z) {
        strArr.getClass();
        iArr.getClass();
        return new cgu(new xz0(this, iArr, z, strArr, (Continuation) null));
    }

    public List f() {
        fww fwwVar;
        if (Build.VERSION.SDK_INT >= 32 && (fwwVar = (fww) this.h) != null) {
            return fwwVar.b();
        }
        ofg ofgVar = sfg.c;
        return cqs.f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Object g(yk6 yk6Var) throws Throwable {
        is00 is00Var;
        n640 n640Var;
        Object value;
        int[] iArr;
        bvt bvtVar = (bvt) this.b;
        if (yk6Var instanceof is00) {
            is00Var = (is00) yk6Var;
            int i = is00Var.k;
            if ((i & Level.ALL_INT) != 0) {
                is00Var.k = i - Level.ALL_INT;
            } else {
                is00Var = new is00(this, yk6Var);
            }
        } else {
            is00Var = new is00(this, yk6Var);
        }
        Object obj = is00Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = is00Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            n640 n640Var2 = bvtVar.g;
            if (!n640Var2.o()) {
                return jaa.b;
            }
            try {
                if (!((AtomicBoolean) this.j).compareAndSet(true, false)) {
                    jaa jaaVar = jaa.b;
                    n640Var2.O();
                    return jaaVar;
                }
                if (!((Boolean) ((Function0) this.k).invoke()).booleanValue()) {
                    jaa jaaVar2 = jaa.b;
                    n640Var2.O();
                    return jaaVar2;
                }
                moq moqVar = new moq(this, continuation, (byte) 25);
                is00Var.h = n640Var2;
                is00Var.k = 1;
                Object objY = bvtVar.y(false, moqVar, is00Var);
                if (objY == vo6Var) {
                    return vo6Var;
                }
                n640Var = n640Var2;
                obj = objY;
            } catch (Throwable th) {
                th = th;
                n640Var = n640Var2;
                n640Var.O();
                throw th;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n640Var = is00Var.h;
            try {
                hzg.W(obj);
            } catch (Throwable th2) {
                th = th2;
                n640Var.O();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            v9d v9dVar = (v9d) this.i;
            set.getClass();
            if (!set.isEmpty()) {
                e6x e6xVar = v9dVar.a;
                do {
                    value = e6xVar.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!e6xVar.k(value, iArr));
            }
            ((xef) this.e).invoke(set);
        }
        n640Var.O();
        return set;
    }

    public void h(tc2 tc2Var) {
        if (!this.a || tc2Var.equals((tc2) this.i)) {
            return;
        }
        this.i = tc2Var;
        ie2 ie2Var = (ie2) ((pe) this.c).c;
        ie2Var.f();
        tc2 tc2Var2 = ie2Var.g;
        if (tc2Var2 == null || tc2Var.equals(tc2Var2)) {
            return;
        }
        ie2Var.g = tc2Var;
        q7c q7cVar = ie2Var.e;
        if (q7cVar != null) {
            q7cVar.f(-1, new r82((byte) 17));
        }
    }

    public boolean i(int[] iArr) {
        return ((kzn) this.h).a(iArr);
    }

    public boolean j(int[] iArr) {
        iArr.getClass();
        return ((kzn) this.h).b(iArr);
    }

    public icg k(lu2 lu2Var) throws Exception {
        hu2 hu2VarQ;
        ubr ubrVar = lu2Var.a;
        hu2 hu2Var = (hu2) ((nv5) this.d).g(lu2Var);
        ArrayList arrayList = ((ku2) this.c).d;
        oo3.x(!arrayList.isEmpty());
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        if ((hu2Var.c == 35 || this.a) && iIntValue == 256) {
            ecf ecfVar = (ecf) this.e;
            ht2 ht2Var = new ht2(hu2Var, ubrVar.e);
            ecfVar.getClass();
            try {
                Object obj = hu2Var.a;
                int i = hu2Var.c;
                if (i != 35) {
                    if (i != 256 && i != 4101) {
                        throw new IllegalArgumentException("Unexpected format: " + i);
                    }
                    hu2VarQ = ecfVar.o(ht2Var, i);
                } else {
                    hu2VarQ = ecf.q(ht2Var);
                }
                ((icg) obj).close();
                ((us5) this.i).getClass();
                wfu wfuVar = new wfu(new wgw(ImageReader.newInstance(hu2VarQ.d.getWidth(), hu2VarQ.d.getHeight(), 256, 2)));
                icg icgVarA = ImageProcessingUtil.a(wfuVar, (byte[]) hu2VarQ.a);
                wfuVar.a();
                Objects.requireNonNull(icgVarA);
                u0b u0bVar = hu2VarQ.b;
                Objects.requireNonNull(u0bVar);
                Rect rect = hu2VarQ.e;
                int i2 = hu2VarQ.f;
                Matrix matrix = hu2VarQ.g;
                b24 b24Var = hu2VarQ.h;
                vud vudVar = (vud) icgVarA;
                Size size = new Size(vudVar.getWidth(), vudVar.d());
                vudVar.getFormat();
                hu2Var = new hu2(icgVarA, u0bVar, vudVar.getFormat(), size, rect, i2, matrix, b24Var);
            } catch (Throwable th) {
                ((icg) hu2Var.a).close();
                throw th;
            }
        }
        ((vs5) this.h).getClass();
        icg icgVar = (icg) hu2Var.a;
        quv quvVar = new quv(icgVar, hu2Var.d, new jt2(icgVar.S0().e(), icgVar.S0().b(), hu2Var.f, hu2Var.g, icgVar.S0().d()));
        Rect rect2 = new Rect(hu2Var.e);
        if (!rect2.intersect(0, 0, quvVar.h, quvVar.i)) {
            rect2.setEmpty();
        }
        synchronized (quvVar.e) {
            quvVar.g = rect2;
        }
        if (arrayList.size() > 1) {
            ubrVar.b.b(quvVar.getFormat());
        }
        return quvVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(String[] strArr, Function0 function0, Function0 function1, yk6 yk6Var) {
        js00 js00Var;
        int[] iArr;
        if (yk6Var instanceof js00) {
            js00Var = (js00) yk6Var;
            int i = js00Var.l;
            if ((i & Level.ALL_INT) != 0) {
                js00Var.l = i - Level.ALL_INT;
            } else {
                js00Var = new js00(this, yk6Var);
            }
        } else {
            js00Var = new js00(this, yk6Var);
        }
        Object objG = js00Var.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = js00Var.l;
        boolean z = true;
        try {
            if (i2 == 0) {
                hzg.W(objG);
                int[] iArr2 = (int[]) A(strArr).c;
                function0.invoke();
                js00Var.h = function1;
                js00Var.i = iArr2;
                js00Var.l = 1;
                objG = g(js00Var);
                if (objG == obj) {
                    return obj;
                }
                iArr = iArr2;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iArr = js00Var.i;
                function1 = js00Var.h;
                hzg.W(objG);
            }
            Set set = (Set) objG;
            if (iArr.length != 0) {
                int length = iArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    if (set.contains(new Integer(iArr[i3]))) {
                        break;
                    }
                    i3++;
                }
            } else if (set.isEmpty()) {
                z = false;
                break;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            function1.invoke();
            return boolValueOf;
        } catch (Throwable th) {
            function1.invoke();
            throw th;
        }
    }

    public void m(Function0 function0, Function0 function1) {
        function0.getClass();
        function1.getClass();
        if (((AtomicBoolean) this.j).compareAndSet(false, true)) {
            function0.invoke();
            ln1.f0(((bvt) this.b).j(), new oo6("Room Invalidation Tracker Refresh"), null, new sey((Object) this, (Object) function1, (Continuation) null, (byte) 29), 2);
        }
    }

    public void n() {
        this.a = false;
    }

    public void o(ew3 ew3Var) {
        if (ew3Var != null) {
            this.f = ew3Var;
        } else {
            a(10);
            throw null;
        }
    }

    public void p(i6l i6lVar) {
        this.c = i6lVar;
    }

    public void q(de1 de1Var) {
        this.k = de1Var;
    }

    public void r(ekr ekrVar) {
        this.e = ekrVar;
    }

    public void s(eh8 eh8Var) {
        this.b = eh8Var;
    }

    public void t(i410 i410Var) {
        if (i410Var != null) {
            this.g = i410Var;
        } else {
            a(15);
            throw null;
        }
    }

    public void u(zt8 zt8Var) {
        if (zt8Var != null) {
            this.d = zt8Var;
        } else {
            a(8);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (defpackage.t2j.P(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        if (defpackage.t2j.P(r11, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d9, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d7 -> B:28:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object v(defpackage.un00 r18, int r19, defpackage.yk6 r20) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps00.v(un00, int, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0080 -> B:19:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object w(defpackage.un00 r9, int r10, defpackage.yk6 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.ls00
            if (r0 == 0) goto L13
            r0 = r11
            ls00 r0 = (defpackage.ls00) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            ls00 r0 = new ls00
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.m
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            int r8 = r0.l
            int r9 = r0.k
            java.lang.String[] r10 = r0.j
            java.lang.String r2 = r0.i
            hvq r4 = r0.h
            defpackage.hzg.W(r11)
            r11 = r10
            r10 = r4
            goto L83
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L3a:
            defpackage.hzg.W(r11)
            java.lang.Object r8 = r8.g
            java.lang.String[] r8 = (java.lang.String[]) r8
            r8 = r8[r10]
            java.lang.String[] r10 = defpackage.ps00.l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L4e:
            if (r9 >= r8) goto L85
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = defpackage.fbu.d(r6, r5, r4)
            r0.h = r10
            r0.i = r2
            r0.j = r11
            r0.k = r9
            r0.l = r8
            r0.o = r3
            java.lang.Object r4 = defpackage.t2j.P(r10, r4, r0)
            if (r4 != r1) goto L83
            return r1
        L83:
            int r9 = r9 + r3
            goto L4e
        L85:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps00.w(un00, int, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object x(yk6 yk6Var) throws Throwable {
        ms00 ms00Var;
        Throwable th;
        n640 n640Var;
        bvt bvtVar = (bvt) this.b;
        if (yk6Var instanceof ms00) {
            ms00Var = (ms00) yk6Var;
            int i = ms00Var.k;
            if ((i & Level.ALL_INT) != 0) {
                ms00Var.k = i - Level.ALL_INT;
            } else {
                ms00Var = new ms00(this, yk6Var);
            }
        } else {
            ms00Var = new ms00(this, yk6Var);
        }
        Object obj = ms00Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ms00Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            n640 n640Var2 = bvtVar.g;
            if (n640Var2.o()) {
                try {
                    dpu dpuVar = new dpu(this, continuation, (byte) 12);
                    ms00Var.h = n640Var2;
                    ms00Var.k = 1;
                    if (bvtVar.y(false, dpuVar, ms00Var) == vo6Var) {
                        return vo6Var;
                    }
                    n640Var = n640Var2;
                    n640Var.O();
                } catch (Throwable th2) {
                    th = th2;
                    n640Var = n640Var2;
                    n640Var.O();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n640Var = ms00Var.h;
            try {
                hzg.W(obj);
                n640Var.O();
            } catch (Throwable th3) {
                th = th3;
                n640Var.O();
                throw th;
            }
        }
        return Unit.a;
    }

    public void z() {
        List listF = f();
        Context context = (Context) this.b;
        pc2 pc2Var = (pc2) this.k;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.j;
        cqs cqsVar = tc2.e;
        h(tc2.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), pc2Var, audioDeviceInfo, listF));
    }

    public ps00(fkr fkrVar) {
        this.k = fkrVar;
        this.b = fkrVar.h();
        this.c = fkrVar.k();
        this.d = fkrVar.getVisibility();
        this.e = null;
        this.f = fkrVar.b();
        this.g = i410.a;
        this.a = true;
        this.h = fkrVar.v;
        this.i = fkrVar.getName();
        this.j = fkrVar.getType();
    }
}
