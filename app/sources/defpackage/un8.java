package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.EditText;
import android.widget.TextView;
import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import com.qazaqtour.model.rpc.response.UserCollectionResponse;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class un8 implements mcw, ih8, bn4, thy, x3e, hoi {
    public final /* synthetic */ byte b;
    public Object c;

    public un8(byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = Handler.createAsync(Looper.getMainLooper());
                break;
            case 3:
                this.c = new qsw();
                break;
            case 11:
                this.c = new fzq((byte) 6);
                break;
            case 14:
                this.c = new oh9((byte) 2);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r3.equals("greater") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r3.equals("less") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r3.equals("version less") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r1 >= 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        if (r3.equals("version greater") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        if (r1 <= 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        if (r3.equals("less or equal") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r1 > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        if (r3.equals("greater or equal") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
    
        if (r1 < 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r3.equals("version less or equal") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r3.equals("version greater or equal") != false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean D(java.lang.Comparable r1, java.lang.Comparable r2, java.lang.String r3) {
        /*
            int r1 = r1.compareTo(r2)
            int r2 = r3.hashCode()
            r0 = 0
            switch(r2) {
                case -1559257059: goto L52;
                case -1506980514: goto L47;
                case -219951950: goto L3c;
                case -160908319: goto L31;
                case 3318169: goto L28;
                case 283601914: goto L1f;
                case 1539870309: goto L16;
                case 1994146838: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L5f
        Ld:
            java.lang.String r2 = "version less or equal"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
            goto L4f
        L16:
            java.lang.String r2 = "version greater or equal"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
            goto L5a
        L1f:
            java.lang.String r2 = "greater"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
            goto L44
        L28:
            java.lang.String r2 = "less"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
            goto L39
        L31:
            java.lang.String r2 = "version less"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
        L39:
            if (r1 >= 0) goto L5e
            goto L5c
        L3c:
            java.lang.String r2 = "version greater"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
        L44:
            if (r1 <= 0) goto L5e
            goto L5c
        L47:
            java.lang.String r2 = "less or equal"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
        L4f:
            if (r1 > 0) goto L5e
            goto L5c
        L52:
            java.lang.String r2 = "greater or equal"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5f
        L5a:
            if (r1 < 0) goto L5e
        L5c:
            r1 = 1
            return r1
        L5e:
            return r0
        L5f:
            java.lang.String r1 = "Unexpected comparison operator "
            java.lang.String r1 = r1.concat(r3)
            defpackage.k530.l(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un8.D(java.lang.Comparable, java.lang.Comparable, java.lang.String):boolean");
    }

    public static boolean E(String str, String str2, Set set, Function1 function1) {
        Comparable comparable = (Comparable) function1.invoke(str);
        Set set2 = set;
        ArrayList arrayList = new ArrayList();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            Object objInvoke = function1.invoke(it.next());
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        if (comparable == null || setQ0.isEmpty()) {
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                if (D(str, (String) it2.next(), str2)) {
                    return true;
                }
            }
            return false;
        }
        Set set3 = setQ0;
        if ((set3 instanceof Collection) && set3.isEmpty()) {
            return false;
        }
        Iterator it3 = set3.iterator();
        while (it3.hasNext()) {
            if (D(comparable, (Comparable) it3.next(), str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean F(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = str2.toLowerCase(locale);
            lowerCase2.getClass();
            if (StringsKt.L(lowerCase, lowerCase2, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(String str, Set set) {
        Set<String> set2 = set;
        boolean z = set2 instanceof Collection;
        if (!z || !set2.isEmpty()) {
            for (String str2 : set2) {
                Locale locale = Locale.ROOT;
                String lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.equals("true") ? true : lowerCase.equals("false")) {
                    String lowerCase2 = str.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (!lowerCase2.equals("true") && !lowerCase2.equals("false")) {
                        break;
                    }
                    if (z && set2.isEmpty()) {
                        return false;
                    }
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        String lowerCase3 = ((String) it.next()).toLowerCase(Locale.ROOT);
                        lowerCase3.getClass();
                        if (lowerCase3.equals(lowerCase2)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return set.contains(str);
    }

    public static boolean J(String str, Set set) {
        Set set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (new Regex((String) it.next()).f(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(Set set, Set set2) {
        if (set.size() < set2.size()) {
            return false;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (!I((String) it.next(), set)) {
                return false;
            }
        }
        return true;
    }

    public static String d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            t9h t9hVar = wva.a;
            return t9hVar.c(jq6.i0(t9hVar.b, tos.b(bah.class)), wva.d((Map) obj));
        }
        if (!(obj instanceof Collection)) {
            return obj.toString();
        }
        t9h t9hVar2 = wva.a;
        return t9hVar2.c(jq6.i0(t9hVar2.b, tos.b(w8h.class)), wva.b((Collection) obj));
    }

    public wq10 A(UserCollectionResponse userCollectionResponse) {
        long jM;
        if (userCollectionResponse == null || userCollectionResponse.getUsers() == null) {
            return null;
        }
        List<wq10> users = userCollectionResponse.getUsers();
        users.getClass();
        if (users.isEmpty()) {
            return null;
        }
        wq10 wq10Var = userCollectionResponse.getUsers().get(0);
        v78 v78Var = (v78) ((xhf) this.c);
        ca20 ca20VarV = v78Var.x.v(wq10Var.getRemoteId());
        if (ca20VarV != null) {
            wq10Var.setLocalId(ca20VarV.a);
            v78Var.V(wq10Var);
            jM = ca20VarV.a;
        } else {
            jM = v78Var.M(wq10Var);
        }
        wq10Var.setLocalId(jM);
        return wq10Var;
    }

    public void B(String str, Map map) {
        map.getClass();
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), ((tc0) entry.getValue()).toString());
        }
        je50 je50Var = ((FirebaseAnalytics) this.c).a;
        je50Var.getClass();
        je50Var.g(new as50(je50Var, null, str, bundle, false));
    }

    public void C(Bundle bundle, String str) {
        y8c y8cVar = y8c.a;
        if (s620.b()) {
            ((ao1) this.c).f(bundle, str);
        }
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H(rr4.l("state_", tos.a.b(((pm9) this.c).b.getClass()).A()));
    }

    public void L(Activity activity) {
        oh9 oh9Var = (oh9) this.c;
        ArrayList<WeakReference> arrayList = (ArrayList) oh9Var.b;
        for (WeakReference weakReference : arrayList) {
            if (weakReference.get() == activity) {
                arrayList.remove(weakReference);
                break;
            }
        }
        activity.getWindow().removeOnFrameMetricsAvailableListener((j0e) oh9Var.d);
    }

    public boolean M(bvh bvhVar) {
        if (!bvhVar.I()) {
            gmg.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((qsw) this.c).remove(bvhVar);
    }

    public x9l N(f5h f5hVar) {
        qxh qxhVar;
        kns knsVar = (kns) f5hVar;
        evd evdVarD = knsVar.d();
        if (evdVarD == null || f9i.SOURCE != null) {
            kns knsVarG = knsVar.g();
            if (knsVarG != null) {
                x9l x9lVarN = N(knsVarG);
                kuk kukVarG0 = x9lVarN != null ? x9lVarN.g0() : null;
                do4 do4VarC = kukVarG0 != null ? kukVarG0.c(knsVar.f(), y3n.FROM_JAVA_LOADER) : null;
                if (do4VarC instanceof x9l) {
                    return (x9l) do4VarC;
                }
            } else if (evdVarD != null && (qxhVar = (qxh) CollectionsKt.firstOrNull(a.c(((rxh) this.c).d(evdVarD.b())))) != null) {
                wxh wxhVar = qxhVar.l.d;
                wxhVar.getClass();
                return wxhVar.v(knsVar.f(), knsVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:58:0x016c  */
    /* JADX WARN: Code duplicated, block: B:59:0x016f  */
    public void O(q4e q4eVar, StringBuilder sb) {
        String strQ;
        boolean z;
        sb.getClass();
        p69 p69Var = (p69) this.c;
        t69 t69Var = p69Var.a;
        if (!t69Var.A()) {
            if (!t69Var.z()) {
                List listU = q4eVar.U();
                listU.getClass();
                p69Var.u(sb, listU);
                p69Var.q(sb, q4eVar, null);
                zt8 visibility = q4eVar.getVisibility();
                visibility.getClass();
                p69Var.Z(visibility, sb);
                p69Var.E(q4eVar, sb);
                if (t69Var.t()) {
                    p69Var.C(q4eVar, sb);
                }
                p69Var.K(q4eVar, sb);
                if (t69Var.t()) {
                    boolean z2 = false;
                    if (q4eVar.isOperator()) {
                        Collection collectionI = q4eVar.i();
                        collectionI.getClass();
                        Collection collection = collectionI;
                        if (!collection.isEmpty()) {
                            Iterator it = collection.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((q4e) it.next()).isOperator()) {
                                        if (!t69Var.m()) {
                                            z = false;
                                        }
                                    }
                                }
                            }
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    if (q4eVar.isInfix()) {
                        Collection collectionI2 = q4eVar.i();
                        collectionI2.getClass();
                        Collection collection2 = collectionI2;
                        if (!collection2.isEmpty()) {
                            Iterator it2 = collection2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((q4e) it2.next()).isInfix()) {
                                        if (!t69Var.m()) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                z2 = true;
                                break;
                            }
                        }
                        z2 = true;
                        break;
                    }
                    p69Var.F("tailrec", sb, q4eVar.u());
                    p69Var.F("suspend", sb, q4eVar.isSuspend());
                    p69Var.F("inline", sb, q4eVar.isInline());
                    p69Var.F("infix", sb, z2);
                    p69Var.F("operator", sb, z);
                } else {
                    p69Var.F("suspend", sb, q4eVar.isSuspend());
                }
                p69Var.B(q4eVar, sb);
                if (t69Var.D()) {
                    if (q4eVar.X()) {
                        sb.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (q4eVar.Z()) {
                        sb.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb.append(p69Var.A("fun"));
            sb.append(ServerSentEventKt.SPACE);
            List typeParameters = q4eVar.getTypeParameters();
            typeParameters.getClass();
            p69Var.V(typeParameters, sb, true);
            p69Var.N(q4eVar, sb);
        }
        p69Var.H(q4eVar, sb, true);
        List listX = q4eVar.x();
        listX.getClass();
        p69Var.Y(listX, q4eVar.N(), sb);
        p69Var.O(q4eVar, sb);
        vmh returnType = q4eVar.getReturnType();
        u04 u04Var = t69Var.l;
        dgh[] dghVarArr = t69.Z;
        if (!((Boolean) u04Var.getValue(t69Var, dghVarArr[10])).booleanValue()) {
            if (((Boolean) t69Var.k.getValue(t69Var, dghVarArr[9])).booleanValue() || returnType == null) {
                sb.append(": ");
                if (returnType == null) {
                    strQ = "[NULL]";
                } else {
                    strQ = p69Var.Q(returnType);
                }
                sb.append(strQ);
            } else {
                ckl cklVar = zkh.e;
                if (!zkh.E(returnType, j2x.d)) {
                    sb.append(": ");
                    if (returnType == null) {
                        strQ = "[NULL]";
                    } else {
                        strQ = p69Var.Q(returnType);
                    }
                    sb.append(strQ);
                }
            }
        }
        List typeParameters2 = q4eVar.getTypeParameters();
        typeParameters2.getClass();
        p69Var.a0(sb, typeParameters2);
    }

    public void P(akr akrVar, StringBuilder sb, String str) {
        p69 p69Var = (p69) this.c;
        int i = n69.a[p69Var.a.w().ordinal()];
        if (i == 1) {
            p69Var.C(akrVar, sb);
            sb.append(str.concat(" for "));
            ekr ekrVarR0 = akrVar.r0();
            ekrVarR0.getClass();
            p69Var.M(ekrVarR0, sb);
            return;
        }
        if (i == 2) {
            O(akrVar, sb);
        } else {
            if (i == 3) {
                return;
            }
            k530.a();
        }
    }

    @Override // defpackage.ih8
    public Object a(hkr hkrVar, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        P(hkrVar, sb, "getter");
        return Unit.a;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        switch (this.b) {
            case 15:
                Object[] objArr = (Object[]) obj;
                if (objArr.length == 2) {
                    return ((ga3) this.c).apply(objArr[0], objArr[1]);
                }
                rbc.g(objArr.length, "Array of size 2 expected but got ");
                return null;
            default:
                Object[] objArr2 = (Object[]) obj;
                if (objArr2.length == 3) {
                    return ((z3e) this.c).a(objArr2[0], objArr2[1], objArr2[2]);
                }
                rbc.g(objArr2.length, "Array of size 3 expected but got ");
                return null;
        }
    }

    public void b(bvh bvhVar) {
        if (!bvhVar.I()) {
            gmg.b("DepthSortedSet.add called on an unattached node");
        }
        ((qsw) this.c).add(bvhVar);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x013e  */
    public String c(nva nvaVar, vva vvaVar) {
        byte b;
        int iRotateLeft;
        long j;
        long j2;
        long j3;
        int iIntValue;
        fzq fzqVar = (fzq) this.c;
        fzqVar.Q(new ova(vvaVar, nvaVar, (byte) 0));
        dva dvaVar = vvaVar.a;
        String str = vvaVar.c;
        byte b2 = 3;
        if (dvaVar == null) {
            fzqVar.Q(new v91(vvaVar, b2));
            return str;
        }
        String strD = d(o41.U(nvaVar, dvaVar.a));
        fzqVar.Q(new v91(strD, (byte) 4));
        if (strD != null && strD.length() != 0) {
            byte[] bArrL = c.l(dvaVar.b + '/' + strD);
            int length = bArrL.length;
            int i = length >> 2;
            int i2 = 0;
            int iRotateLeft2 = 0;
            while (true) {
                b = 5;
                if (i2 >= i) {
                    break;
                }
                int i3 = i2 << 2;
                int i4 = ((bArrL[i3 + 1] & 255) << 16) | ((bArrL[i3] & 255) << 24) | ((bArrL[i3 + 2] & 255) << 8) | (bArrL[i3 + 3] & 255);
                iRotateLeft2 = (Integer.rotateLeft(iRotateLeft2 ^ (Integer.rotateLeft((((i4 & 255) << 24) | (((((-16777216) & i4) >>> 24) | ((16711680 & i4) >>> 8)) | ((65280 & i4) << 8))) * (-862048943), 15) * 461845907), 13) * 5) - 430675100;
                i2++;
            }
            int i5 = i << 2;
            int i6 = length - i5;
            if (i6 == 1) {
                iRotateLeft = Integer.rotateLeft((bArrL[i5] & 255) * (-862048943), 15);
            } else if (i6 != 2) {
                if (i6 == 3) {
                    iRotateLeft = Integer.rotateLeft(((bArrL[i5] & 255) ^ (((bArrL[i5 + 2] & 255) << 16) ^ ((bArrL[i5 + 1] & 255) << 8))) * (-862048943), 15);
                }
                int i7 = iRotateLeft2 ^ length;
                int i8 = (i7 ^ (i7 >>> 16)) * (-2048144789);
                int i9 = (i8 ^ (i8 >>> 13)) * (-1028477387);
                j = ((long) (i9 ^ (i9 >>> 16))) & 4294967295L;
                j2 = j % 100;
                j3 = j / 100;
                if ((j ^ 100) < 0 && 100 * j3 != j) {
                    j3--;
                }
                for (ava avaVar : dvaVar.c) {
                    iIntValue = ((Number) avaVar.a.get(0)).intValue();
                    int iIntValue2 = ((Number) avaVar.a.get(1)).intValue();
                    if (iIntValue > j2 && j2 < iIntValue2) {
                        for (mva mvaVar : avaVar.b) {
                            int iIntValue3 = ((Number) mvaVar.b.get(0)).intValue();
                            int iIntValue4 = ((Number) mvaVar.b.get(1)).intValue();
                            if (iIntValue3 <= j3 && j3 < iIntValue4) {
                                fzqVar.Q(new v91(mvaVar, b));
                                return mvaVar.a;
                            }
                        }
                    }
                }
            } else {
                iRotateLeft = Integer.rotateLeft(((bArrL[i5] & 255) ^ ((bArrL[i5 + 1] & 255) << 8)) * (-862048943), 15);
            }
            iRotateLeft2 ^= iRotateLeft * 461845907;
            int i10 = iRotateLeft2 ^ length;
            int i11 = (i10 ^ (i10 >>> 16)) * (-2048144789);
            int i12 = (i11 ^ (i11 >>> 13)) * (-1028477387);
            j = ((long) (i12 ^ (i12 >>> 16))) & 4294967295L;
            j2 = j % 100;
            j3 = j / 100;
            if ((j ^ 100) < 0) {
                j3--;
            }
            while (r0.hasNext()) {
                iIntValue = ((Number) avaVar.a.get(0)).intValue();
                int iIntValue5 = ((Number) avaVar.a.get(1)).intValue();
                if (iIntValue > j2) {
                }
            }
        } else if (((d7i) fzqVar.c).compareTo(d7i.VERBOSE) <= 0) {
            System.out.println((Object) u.p(new StringBuilder("VERBOSE ["), (String) fzqVar.d, "] Selected bucketing value is null or empty."));
        }
        return str;
    }

    public String e(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            g9h g9hVar = (g9h) this.c;
            yah yahVar = new yah(stringWriter, g9hVar.b, g9hVar.c, g9hVar.d, g9hVar.e);
            yahVar.h(obj);
            yahVar.j();
            yahVar.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // defpackage.ih8
    public Object f(lc20 lc20Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        ((p69) this.c).X(lc20Var, true, sb, true);
        return Unit.a;
    }

    @Override // defpackage.ih8
    public Object g(awh awhVar, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        sb.append(awhVar.getName());
        return Unit.a;
    }

    @Override // defpackage.thy
    public String getName() {
        return "download_indicator_button";
    }

    @Override // defpackage.ih8
    public Object h(b89 b89Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        p69 p69Var = (p69) this.c;
        p69Var.getClass();
        p69Var.q(sb, b89Var, null);
        zt8 visibility = b89Var.getVisibility();
        visibility.getClass();
        p69Var.Z(visibility, sb);
        p69Var.C(b89Var, sb);
        sb.append(p69Var.A("typealias"));
        sb.append(ServerSentEventKt.SPACE);
        p69Var.H(b89Var, sb, true);
        p69Var.V(b89Var.K(), sb, false);
        p69Var.s(b89Var, sb);
        sb.append(" = ");
        sb.append(p69Var.Q(b89Var.s0()));
        return Unit.a;
    }

    @Override // defpackage.ih8
    public Object i(aal aalVar, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        ((p69) this.c).H(aalVar, sb, true);
        return Unit.a;
    }

    @Override // defpackage.ih8
    public /* bridge */ /* synthetic */ Object j(q4e q4eVar, Object obj) {
        O(q4eVar, (StringBuilder) obj);
        return Unit.a;
    }

    @Override // defpackage.ih8
    public Object k(x9l x9lVar, Object obj) throws IOException {
        zm4 zm4VarJ0;
        String str;
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        p69 p69Var = (p69) this.c;
        t69 t69Var = p69Var.a;
        byte b = 1;
        boolean z = x9lVar.L() == ln4.ENUM_ENTRY;
        if (!t69Var.A()) {
            List listD = x9lVar.D();
            listD.getClass();
            p69Var.u(sb, listD);
            p69Var.q(sb, x9lVar, null);
            if (!z) {
                zt8 visibility = x9lVar.getVisibility();
                visibility.getClass();
                p69Var.Z(visibility, sb);
            }
            if ((x9lVar.L() != ln4.INTERFACE || x9lVar.k() != i6l.ABSTRACT) && (!x9lVar.L().isSingleton() || x9lVar.k() != i6l.FINAL)) {
                i6l i6lVarK = x9lVar.k();
                i6lVarK.getClass();
                p69Var.D(i6lVarK, sb, p69.n(x9lVar));
            }
            p69Var.C(x9lVar, sb);
            p69Var.F("inner", sb, t69Var.u().contains(r69.INNER) && x9lVar.g());
            p69Var.F("data", sb, t69Var.u().contains(r69.DATA) && x9lVar.m0());
            p69Var.F("inline", sb, t69Var.u().contains(r69.INLINE) && x9lVar.isInline());
            p69Var.F("value", sb, t69Var.u().contains(r69.VALUE) && x9lVar.o0());
            p69Var.F("fun", sb, t69Var.u().contains(r69.FUN) && x9lVar.n0());
            if (x9lVar.l0()) {
                str = "companion object";
            } else {
                switch (j69.a[x9lVar.L().ordinal()]) {
                    case 1:
                        str = Action.CLASS_ATTRIBUTE;
                        break;
                    case 2:
                        str = "interface";
                        break;
                    case 3:
                        str = "enum class";
                        break;
                    case 4:
                        str = "object";
                        break;
                    case 5:
                        str = "annotation class";
                        break;
                    case 6:
                        str = "enum entry";
                        break;
                    default:
                        k530.a();
                        return null;
                }
            }
            sb.append(p69Var.A(str));
        }
        if (w69.l(x9lVar)) {
            if (((Boolean) t69Var.G.getValue(t69Var, t69.Z[31])).booleanValue()) {
                if (t69Var.A()) {
                    sb.append("companion object");
                }
                p69.P(sb);
                eh8 eh8VarH = x9lVar.h();
                if (eh8VarH != null) {
                    sb.append("of ");
                    ckl name = eh8VarH.getName();
                    name.getClass();
                    sb.append(p69Var.G(name, false));
                }
            }
            if (t69Var.D() || !Intrinsics.f(x9lVar.getName(), vww.b)) {
                if (!t69Var.A()) {
                    p69.P(sb);
                }
                ckl name2 = x9lVar.getName();
                name2.getClass();
                sb.append(p69Var.G(name2, true));
            }
        } else {
            if (!t69Var.A()) {
                p69.P(sb);
            }
            p69Var.H(x9lVar, sb, true);
        }
        if (!z) {
            List listK = x9lVar.K();
            listK.getClass();
            p69Var.V(listK, sb, false);
            p69Var.s(x9lVar, sb);
            if (!x9lVar.L().isSingleton() && ((Boolean) t69Var.i.getValue(t69Var, t69.Z[7])).booleanValue() && (zm4VarJ0 = x9lVar.j0()) != null) {
                sb.append(ServerSentEventKt.SPACE);
                p69Var.q(sb, zm4VarJ0, null);
                zt8 visibility2 = zm4VarJ0.getVisibility();
                visibility2.getClass();
                p69Var.Z(visibility2, sb);
                sb.append(p69Var.A("constructor"));
                List listX = zm4VarJ0.x();
                listX.getClass();
                p69Var.Y(listX, zm4VarJ0.N(), sb);
            }
            if (!((Boolean) t69Var.x.getValue(t69Var, t69.Z[22])).booleanValue() && !zkh.F(x9lVar.H())) {
                Collection collectionC = x9lVar.f().c();
                collectionC.getClass();
                if (!collectionC.isEmpty() && (collectionC.size() != 1 || !zkh.y((vmh) collectionC.iterator().next()))) {
                    p69.P(sb);
                    sb.append(": ");
                    CollectionsKt.a0(collectionC, sb, ", ", null, null, new m69(p69Var, b), 60);
                }
            }
            p69Var.a0(sb, listK);
        }
        return Unit.a;
    }

    @Override // defpackage.hoi
    public void l(int i, int i2) {
        ((v7f) this.c).notifyItemRangeInserted(i, i2);
    }

    @Override // defpackage.mcw
    public void lock() {
        ((ReentrantLock) this.c).lock();
    }

    @Override // defpackage.hoi
    public void m(int i, int i2) {
        ((v7f) this.c).notifyItemRangeRemoved(i, i2);
    }

    @Override // defpackage.ih8
    public Object n(oro oroVar, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        p69 p69Var = (p69) this.c;
        p69Var.getClass();
        evd evdVar = oroVar.g;
        sb.append(p69Var.A("package-fragment"));
        fvd fvdVar = evdVar.a;
        fvdVar.getClass();
        String strM = p69Var.m(jq6.Y(fvd.f(fvdVar)));
        if (strM.length() > 0) {
            sb.append(ServerSentEventKt.SPACE);
            sb.append(strM);
        }
        if (p69Var.a.p()) {
            sb.append(" in ");
            p69Var.H(oroVar.h(), sb, false);
        }
        return Unit.a;
    }

    @Override // defpackage.hoi
    public void o(int i, int i2, Object obj) {
        ((v7f) this.c).notifyItemRangeChanged(i, i2, obj);
    }

    @Override // defpackage.ih8
    public Object p(k6 k6Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        ((p69) this.c).T(k6Var, sb, true);
        return Unit.a;
    }

    @Override // defpackage.hoi
    public void q(int i, int i2) {
        ((v7f) this.c).notifyItemMoved(i, i2);
    }

    public w5x r() {
        r8a r8aVarA = r8a.a();
        if (r8aVarA.c() == 1) {
            return new gfg(true);
        }
        kqw kqwVarD = b.d(Boolean.FALSE, vlf.t);
        r8aVarA.h(new tn8(kqwVarD, this));
        return kqwVarD;
    }

    @Override // defpackage.ih8
    public Object s(rkr rkrVar, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        P(rkrVar, sb, "setter");
        return Unit.a;
    }

    @Override // defpackage.bn4
    public an4 t(jn4 jn4Var) {
        an4 an4VarT;
        jn4Var.getClass();
        for (nro nroVar : cn1.Z((qro) this.c, jn4Var.a)) {
            if ((nroVar instanceof yo3) && (an4VarT = ((yo3) nroVar).k.t(jn4Var)) != null) {
                return an4VarT;
            }
        }
        return null;
    }

    public String toString() {
        switch (this.b) {
            case 3:
                return ((qsw) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ih8
    public Object u(l1i l1iVar, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        p69 p69Var = (p69) this.c;
        p69Var.getClass();
        evd evdVar = l1iVar.f;
        sb.append(p69Var.A("package"));
        fvd fvdVar = evdVar.a;
        fvdVar.getClass();
        String strM = p69Var.m(jq6.Y(fvd.f(fvdVar)));
        if (strM.length() > 0) {
            sb.append(ServerSentEventKt.SPACE);
            sb.append(strM);
        }
        if (p69Var.a.p()) {
            sb.append(" in context of ");
            p69Var.H(l1iVar.e, sb, false);
        }
        return Unit.a;
    }

    @Override // defpackage.mcw
    public void unlock() {
        ((ReentrantLock) this.c).unlock();
    }

    public qin v(s0k s0kVar) {
        s0kVar.getClass();
        g43 g43Var = i43.Companion;
        String strG = s0kVar.g();
        g43Var.getClass();
        i43 i43VarA = g43.a(strG);
        if (i43VarA == null) {
            i43VarA = g43.b();
        }
        String strK = s0kVar.k();
        i43VarA.getClass();
        return new qin(((i60) this.c).j(i43VarA, strK), new mqe(new m1e((byte) 28), (byte) 6), (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(s0k s0kVar, yk6 yk6Var) {
        uwe uweVar;
        if (yk6Var instanceof uwe) {
            uweVar = (uwe) yk6Var;
            int i = uweVar.j;
            if ((i & Level.ALL_INT) != 0) {
                uweVar.j = i - Level.ALL_INT;
            } else {
                uweVar = new uwe(this, yk6Var);
            }
        } else {
            uweVar = new uwe(this, yk6Var);
        }
        Object objB0 = uweVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uweVar.j;
        if (i2 == 0) {
            hzg.W(objB0);
            nw3 nw3VarI = cn1.i(v(s0kVar));
            uweVar.j = 1;
            objB0 = k4q.b0(nw3VarI, uweVar);
            if (objB0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB0);
        }
        Iterable<String> iterable = (Iterable) objB0;
        ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
        for (String str : iterable) {
            str.getClass();
            arrayList.add(twe.a(str));
        }
        return CollectionsKt.Q0(arrayList);
    }

    public qbw x(String str) {
        ta20 zl6Var;
        List listR;
        Feature feature;
        str.getClass();
        ((vse) this.c).getClass();
        List<Feature> listFeatures = FeatureCollection.fromJson(str).features();
        Geometry geometry = (listFeatures == null || (feature = (Feature) CollectionsKt.U(listFeatures)) == null) ? null : feature.geometry();
        int iA = phd.A(geometry);
        if (iA == 0) {
            List<List<Point>> listCoordinates = ((Polygon) geometry).coordinates();
            listCoordinates.getClass();
            ArrayList<Point> arrayListR = jz4.r(listCoordinates);
            ArrayList arrayList = new ArrayList(jz4.q(10, arrayListR));
            for (Point point : arrayListR) {
                point.getClass();
                arrayList.add(j740.c0(point));
            }
            zl6Var = new zl6(arrayList);
        } else if (iA != 1) {
            zl6Var = null;
        } else {
            List<List<List<Point>>> listCoordinates2 = ((MultiPolygon) geometry).coordinates();
            listCoordinates2.getClass();
            ArrayList<List> arrayListR2 = jz4.r(listCoordinates2);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayListR2));
            for (List list : arrayListR2) {
                list.getClass();
                List list2 = list;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(j740.c0((Point) it.next()));
                }
                arrayList2.add(arrayList3);
            }
            zl6Var = new yl6(arrayList2);
        }
        if (zl6Var == null) {
            return null;
        }
        int iY = phd.y(zl6Var);
        if (iY == 0) {
            listR = jz4.r(((yl6) zl6Var).j0());
        } else {
            if (iY != 1) {
                k530.a();
                return null;
            }
            listR = ((zl6) zl6Var).j0();
        }
        return bb20.J0(listR);
    }

    @Override // defpackage.ih8
    public Object y(fkr fkrVar, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        ((p69) this.c).M(fkrVar, sb);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    @Override // defpackage.ih8
    public Object z(zm4 zm4Var, Object obj) {
        boolean z;
        zm4 zm4VarJ0;
        boolean z2 = zm4Var.F;
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        p69 p69Var = (p69) this.c;
        p69Var.getClass();
        p69Var.q(sb, zm4Var, null);
        t69 t69Var = p69Var.a;
        if (t69Var.x() || zm4Var.B0().k() != i6l.SEALED) {
            zt8 visibility = zm4Var.getVisibility();
            visibility.getClass();
            if (p69Var.Z(visibility, sb)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        p69Var.B(zm4Var, sb);
        u04 u04Var = t69Var.P;
        dgh[] dghVarArr = t69.Z;
        boolean z3 = ((Boolean) u04Var.getValue(t69Var, dghVarArr[40])).booleanValue() || !z2 || z;
        if (z3) {
            sb.append(p69Var.A("constructor"));
        }
        x9l x9lVarC0 = zm4Var.h();
        x9lVarC0.getClass();
        if (t69Var.y()) {
            if (z3) {
                sb.append(ServerSentEventKt.SPACE);
            }
            p69Var.H(x9lVarC0, sb, true);
            p69Var.V(zm4Var.getTypeParameters(), sb, false);
        }
        List listX = zm4Var.x();
        listX.getClass();
        p69Var.Y(listX, zm4Var.N(), sb);
        if (((Boolean) t69Var.q.getValue(t69Var, dghVarArr[15])).booleanValue() && !z2 && (zm4VarJ0 = x9lVarC0.j0()) != null) {
            List listX2 = zm4VarJ0.x();
            listX2.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listX2) {
                lc20 lc20Var = (lc20) obj2;
                if (!lc20Var.t0() && lc20Var.w0() == null) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" : ");
                sb.append(p69Var.A("this"));
                sb.append(CollectionsKt.b0(arrayList, ", ", "(", ")", a29.r, 24));
            }
        }
        if (t69Var.y()) {
            p69Var.a0(sb, zm4Var.getTypeParameters());
        }
        return Unit.a;
    }

    public un8(vse vseVar) {
        this.b = (byte) 17;
        vseVar.getClass();
        this.c = vseVar;
    }

    public un8(xhf xhfVar) {
        this.b = (byte) 21;
        xhfVar.getClass();
        this.c = xhfVar;
    }

    public un8(ofy ofyVar) {
        this.b = (byte) 9;
        ofyVar.getClass();
        this.c = ofyVar;
    }

    public un8(pcz pczVar) {
        this.b = (byte) 19;
        pczVar.getClass();
        this.c = pczVar;
    }

    public un8(Context context, byte b) {
        this.b = b;
        switch (b) {
            case 23:
                this.c = new ao1(context, (String) null);
                break;
            default:
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
                firebaseAnalytics.getClass();
                this.c = firebaseAnalytics;
                break;
        }
    }

    public un8(j4d j4dVar) {
        this.b = (byte) 24;
        j4dVar.getClass();
        this.c = j4dVar;
    }

    public un8(u8h u8hVar) {
        this.b = (byte) 22;
        u8hVar.getClass();
        this.c = u8hVar;
    }

    public un8(l8i l8iVar) {
        this.b = (byte) 28;
        l8iVar.getClass();
        this.c = l8iVar;
    }

    public un8(Context context, String str) {
        this.b = (byte) 23;
        this.c = new ao1(context, str);
    }

    public un8(eor eorVar) {
        this.b = (byte) 12;
        eorVar.getClass();
        this.c = eorVar;
    }

    public un8(TextView textView) {
        this.b = (byte) 8;
        this.c = new h9a(textView);
    }

    public un8(EditText editText) {
        this.b = (byte) 7;
        this.c = new fzq(editText);
    }

    public /* synthetic */ un8(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
