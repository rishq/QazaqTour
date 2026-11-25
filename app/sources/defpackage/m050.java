package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m050 {
    public Object a;
    public Object b;
    public Cloneable c;
    public Object d;
    public Object e;
    public Object f;
    public int g;

    public /* synthetic */ m050(m050 m050Var) {
        this.a = (Context) m050Var.a;
        this.b = (dq50) m050Var.b;
        this.c = (Bundle) m050Var.c;
        this.d = (aq50) m050Var.d;
        this.e = (mxt) m050Var.e;
        this.f = (rg50) m050Var.f;
        this.g = m050Var.g;
    }

    public void a(String str, mml mmlVar) {
        str.getClass();
        mmlVar.getClass();
        ((LinkedHashMap) this.d).put(str, mmlVar);
    }

    public void b(bnl bnlVar) {
        bnlVar.getClass();
        ArrayList arrayListK0 = bb20.k0((LinkedHashMap) this.d, new gnl(bnlVar, (byte) 0));
        if (arrayListK0.isEmpty()) {
            ((ArrayList) this.c).add(bnlVar);
        } else {
            nxa.c("Deep link ", bnlVar.a, " can't be used to open destination ", (enl) this.a, ".\nFollowing required arguments are missing: ", arrayListK0);
        }
    }

    public Bundle c(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        aaa.b.getClass();
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            mml mmlVar = (mml) entry.getValue();
            mmlVar.getClass();
            str.getClass();
            if (mmlVar.c && (obj = mmlVar.e) != null) {
                mmlVar.a.g(bundleX, str, obj);
            }
        }
        if (bundle != null) {
            bundleX.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                mml mmlVar2 = (mml) entry2.getValue();
                boolean z = mmlVar2.d;
                yol yolVar = mmlVar2.a;
                if (!z) {
                    str2.getClass();
                    if (mmlVar2.b || !bundleX.containsKey(str2) || !x9j.U(bundleX, str2)) {
                        try {
                            yolVar.a(bundleX, str2);
                        } catch (IllegalStateException unused) {
                        }
                    }
                    StringBuilder sbU = u.u("Wrong argument type for '", str2, "' in argument savedState. ");
                    sbU.append(yolVar.b());
                    sbU.append(" expected.");
                    throw new IllegalArgumentException(sbU.toString().toString());
                }
            }
        }
        return bundleX;
    }

    public LinkedHashMap d() {
        return (LinkedHashMap) this.d;
    }

    public ArrayList e() {
        return (ArrayList) this.c;
    }

    public int f() {
        return this.g;
    }

    public String g() {
        return (String) this.b;
    }

    public String h() {
        return (String) this.e;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:18:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:72:0x015f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:77:0x0177  */
    /* JADX WARN: Code duplicated, block: B:84:0x019b  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01cb A[SYNTHETIC] */
    public cnl i(c9j c9jVar) {
        boolean z;
        boolean zF;
        boolean zEquals;
        boolean zF2;
        Bundle bundleD;
        int iB;
        boolean z2;
        int i;
        cnl cnlVar;
        Bundle bundleX;
        Regex regex;
        alk alkVarE;
        List listF0;
        int i2;
        List listF1;
        Uri uri = (Uri) c9jVar.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        ArrayList<bnl> arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        cnl cnlVar2 = null;
        for (bnl bnlVar : arrayList) {
            String str = (String) c9jVar.e;
            String str2 = (String) c9jVar.d;
            bnlVar.getClass();
            v2y v2yVar = bnlVar.o;
            v2y v2yVar2 = bnlVar.f;
            String str3 = bnlVar.c;
            String str4 = bnlVar.b;
            if (((Regex) v2yVar2.getValue()) == null) {
                zF = true;
            } else {
                if (uri == null) {
                    zF = false;
                } else {
                    Regex regex2 = (Regex) v2yVar2.getValue();
                    regex2.getClass();
                    z = true;
                    zF = regex2.f(uri.toString());
                }
                if (!zF) {
                    if (str4 == null) {
                        zEquals = z;
                    } else if (str2 == null) {
                        zEquals = false;
                    } else {
                        zEquals = str4.equals(str2);
                    }
                    if (!zEquals) {
                        if (str3 == null) {
                            zF2 = z;
                        } else if (str == null) {
                            zF2 = false;
                        } else {
                            Regex regex3 = (Regex) v2yVar.getValue();
                            regex3.getClass();
                            zF2 = regex3.f(str);
                        }
                        if (!zF2) {
                            if (uri != null) {
                                bundleD = bnlVar.d(uri, linkedHashMap);
                            } else {
                                bundleD = null;
                            }
                            iB = bnlVar.b(uri);
                            if (str2 == null && str2.equals(str4)) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (str != null || str3 == null) {
                                i = -1;
                            } else {
                                Regex regex4 = (Regex) v2yVar.getValue();
                                regex4.getClass();
                                if (regex4.f(str)) {
                                    List listH = new Regex("/").h(0, str3);
                                    if (listH.isEmpty()) {
                                        listF0 = y9a.b;
                                        break;
                                    }
                                    ListIterator listIterator = listH.listIterator(listH.size());
                                    while (true) {
                                        if (!listIterator.hasPrevious()) {
                                            listF0 = y9a.b;
                                            break;
                                        }
                                        if (((String) listIterator.previous()).length() != 0) {
                                            listF0 = CollectionsKt.F0(listIterator.nextIndex() + 1, listH);
                                            break;
                                        }
                                    }
                                    String str5 = (String) listF0.get(0);
                                    String str6 = (String) listF0.get(z ? 1 : 0);
                                    List listH2 = new Regex("/").h(0, str);
                                    if (listH2.isEmpty()) {
                                        i2 = 1;
                                        listF1 = y9a.b;
                                        break;
                                    }
                                    ListIterator listIterator2 = listH2.listIterator(listH2.size());
                                    while (true) {
                                        if (!listIterator2.hasPrevious()) {
                                            i2 = 1;
                                            listF1 = y9a.b;
                                            break;
                                        }
                                        if (((String) listIterator2.previous()).length() != 0) {
                                            i2 = 1;
                                            listF1 = CollectionsKt.F0(listIterator2.nextIndex() + 1, listH2);
                                            break;
                                        }
                                    }
                                    String str7 = (String) listF1.get(0);
                                    String str8 = (String) listF1.get(i2);
                                    i = Intrinsics.f(str5, str7) ? 2 : 0;
                                    if (Intrinsics.f(str6, str8)) {
                                        i++;
                                    }
                                } else {
                                    i = -1;
                                }
                            }
                            if (bundleD != null) {
                                cnlVar = new cnl((enl) this.a, bundleD, bnlVar.p, iB, z2, i);
                                if (cnlVar2 != null || cnlVar.compareTo(cnlVar2) > 0) {
                                    cnlVar2 = cnlVar;
                                }
                            } else if (z2 || i > -1) {
                                aaa.b.getClass();
                                bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                if (uri != null && (regex = (Regex) v2yVar2.getValue()) != null && (alkVarE = regex.e(uri.toString())) != null) {
                                    bnlVar.e(alkVarE, bundleX, linkedHashMap);
                                    if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                                        bnlVar.f(uri, bundleX, linkedHashMap);
                                    }
                                }
                                if (bb20.k0(linkedHashMap, new qyj((Object) bundleX, (byte) 16)).isEmpty()) {
                                    cnlVar = new cnl((enl) this.a, bundleD, bnlVar.p, iB, z2, i);
                                    if (cnlVar2 != null) {
                                        cnlVar2 = cnlVar;
                                    } else {
                                        cnlVar2 = cnlVar;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z = true;
            if (!zF) {
                if (str4 == null) {
                    zEquals = z;
                } else if (str2 == null) {
                    zEquals = false;
                } else {
                    zEquals = str4.equals(str2);
                }
                if (!zEquals) {
                    if (str3 == null) {
                        zF2 = z;
                    } else if (str == null) {
                        zF2 = false;
                    } else {
                        Regex regex5 = (Regex) v2yVar.getValue();
                        regex5.getClass();
                        zF2 = regex5.f(str);
                    }
                    if (!zF2) {
                        if (uri != null) {
                            bundleD = bnlVar.d(uri, linkedHashMap);
                        } else {
                            bundleD = null;
                        }
                        iB = bnlVar.b(uri);
                        if (str2 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (str != null) {
                            i = -1;
                        } else {
                            i = -1;
                        }
                        if (bundleD != null) {
                            cnlVar = new cnl((enl) this.a, bundleD, bnlVar.p, iB, z2, i);
                            if (cnlVar2 != null) {
                                cnlVar2 = cnlVar;
                            } else {
                                cnlVar2 = cnlVar;
                            }
                        } else if (z2) {
                            aaa.b.getClass();
                            bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            if (uri != null) {
                                bnlVar.e(alkVarE, bundleX, linkedHashMap);
                                if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                                    bnlVar.f(uri, bundleX, linkedHashMap);
                                }
                            }
                            if (bb20.k0(linkedHashMap, new qyj((Object) bundleX, (byte) 16)).isEmpty()) {
                                cnlVar = new cnl((enl) this.a, bundleD, bnlVar.p, iB, z2, i);
                                if (cnlVar2 != null) {
                                    cnlVar2 = cnlVar;
                                } else {
                                    cnlVar2 = cnlVar;
                                }
                            }
                        } else {
                            aaa.b.getClass();
                            bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            if (uri != null) {
                                bnlVar.e(alkVarE, bundleX, linkedHashMap);
                                if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                                    bnlVar.f(uri, bundleX, linkedHashMap);
                                }
                            }
                            if (bb20.k0(linkedHashMap, new qyj((Object) bundleX, (byte) 16)).isEmpty()) {
                                cnlVar = new cnl((enl) this.a, bundleD, bnlVar.p, iB, z2, i);
                                if (cnlVar2 != null) {
                                    cnlVar2 = cnlVar;
                                } else {
                                    cnlVar2 = cnlVar;
                                }
                            }
                        }
                    }
                }
            }
        }
        return cnlVar2;
    }

    public cnl j(String str) {
        bnl bnlVar;
        str.getClass();
        v2y v2yVar = (v2y) this.f;
        if (v2yVar == null || (bnlVar = (bnl) v2yVar.getValue()) == null) {
            return null;
        }
        int i = enl.g;
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(str));
        uri.getClass();
        Bundle bundleD = bnlVar.d(uri, (LinkedHashMap) this.d);
        if (bundleD == null) {
            return null;
        }
        return new cnl((enl) this.a, bundleD, bnlVar.p, bnlVar.b(uri), false, -1);
    }

    public void k(int i) {
        this.g = i;
        this.b = null;
    }

    public void l(String str) {
        this.b = str;
    }

    public void m(String str) {
        if (str == null) {
            k(0);
        } else {
            if (StringsKt.T(str)) {
                k530.l("Cannot have an empty route");
                return;
            }
            int i = enl.g;
            String strConcat = "android-app://androidx.navigation/".concat(str);
            ArrayList arrayListK0 = bb20.k0((LinkedHashMap) this.d, new gnl(new bnl(strConcat, null, null), (byte) 1));
            if (!arrayListK0.isEmpty()) {
                StringBuilder sbU = u.u("Cannot set route \"", str, "\" for destination ");
                sbU.append((enl) this.a);
                sbU.append(". Following required arguments are missing: ");
                sbU.append(arrayListK0);
                throw new IllegalArgumentException(sbU.toString().toString());
            }
            this.f = myh.b(new usa(strConcat, (byte) 3));
            k(strConcat.hashCode());
        }
        this.e = str;
    }

    public m050 n() {
        m050 m050Var = new m050();
        m050Var.a = (Context) this.a;
        m050Var.b = (dq50) this.b;
        m050Var.c = (Bundle) this.c;
        m050Var.e = (mxt) this.e;
        m050Var.f = (rg50) this.f;
        return m050Var;
    }

    public m050() {
        this.g = 0;
    }

    public m050(enl enlVar) {
        this.a = enlVar;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
    }
}
