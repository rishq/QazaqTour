package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lb1 implements rb1, p8f {
    public final ArrayList b;

    public lb1(byte b) {
        switch (b) {
            case 3:
                this.b = new ArrayList();
                break;
            case 4:
                this.b = new ArrayList(20);
                break;
            case 5:
                this.b = new ArrayList();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    @Override // defpackage.p8f
    public Object a(Object obj) {
        return (b510) obj;
    }

    @Override // defpackage.rb1
    public t33 a0() {
        ArrayList arrayList = this.b;
        return ((iih) arrayList.get(0)).c() ? new jsq(arrayList, (byte) 0) : new xqp(arrayList);
    }

    @Override // defpackage.p8f
    public Iterator b() {
        return this.b.iterator();
    }

    public void c(Object obj) {
        this.b.add(obj);
    }

    public void d(String str, String str2) {
        str.getClass();
        str2.getClass();
        vbh.l(str);
        vbh.n(str2, str);
        f(str, str2);
    }

    @Override // defpackage.rb1
    public List d0() {
        return this.b;
    }

    public void e(String str) {
        int iQ = StringsKt.Q(str, CoreConstants.COLON_CHAR, 1, 4);
        if (iQ != -1) {
            f(str.substring(0, iQ), str.substring(iQ + 1));
        } else if (str.charAt(0) == ':') {
            f("", str.substring(1));
        } else {
            f("", str);
        }
    }

    public void f(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = this.b;
        arrayList.add(str);
        arrayList.add(StringsKt.r0(str2).toString());
    }

    @Override // defpackage.rb1
    public boolean f0() {
        ArrayList arrayList = this.b;
        return arrayList.size() == 1 && ((iih) arrayList.get(0)).c();
    }

    public void g(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.b;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public void h(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.length() <= 0) {
            k530.l("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                wg3.l(ua20.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                return;
            }
        }
        f(str, str2);
    }

    public void i(Path path) {
        ArrayList arrayList = this.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            at00 at00Var = (at00) arrayList.get(size);
            Matrix matrix = ib20.a;
            if (at00Var != null && !at00Var.a) {
                ib20.a(path, at00Var.d.m() / 100.0f, at00Var.e.m() / 100.0f, at00Var.f.m() / 360.0f);
            }
        }
    }

    public o42 j() {
        ArrayList arrayList = this.b;
        if (arrayList.size() == 2 && arrayList.get(0) != null) {
            return new o42(arrayList.toArray());
        }
        Object[] array = arrayList.toArray();
        Comparator comparator = o42.d;
        for (int i = 0; i < array.length; i += 2) {
            iwg iwgVar = (iwg) array[i];
            if (iwgVar != null && iwgVar.b.isEmpty()) {
                array[i] = null;
            }
        }
        Comparator comparator2 = o42.d;
        uny.b("You must provide an even number of key/value pair arguments.", array.length % 2 == 0);
        if (array.length != 0) {
            Object[] objArr = new Object[array.length];
            System.arraycopy(array, 0, objArr, 0, array.length);
            mfg.d(objArr, 0, array.length, array, comparator2);
            int i2 = 0;
            Object obj = null;
            for (int i3 = 0; i3 < array.length; i3 += 2) {
                Object obj2 = array[i3];
                Object obj3 = array[i3 + 1];
                if (obj2 != null) {
                    if (obj != null && comparator2.compare(obj2, obj) == 0) {
                        i2 -= 2;
                    }
                    if (obj3 == null) {
                        obj = null;
                    } else {
                        int i4 = i2 + 1;
                        array[i2] = obj2;
                        i2 += 2;
                        array[i4] = obj3;
                        obj = obj2;
                    }
                }
            }
            if (array.length != i2) {
                Object[] objArr2 = new Object[i2];
                System.arraycopy(array, 0, objArr2, 0, i2);
                array = objArr2;
            }
        }
        return new o42(array);
    }

    public vkf k() {
        return new vkf((String[]) this.b.toArray(new String[0]));
    }

    public String l(String str) {
        str.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size() - 2;
        int iM = vbh.M(size, 0, -2);
        if (iM > size) {
            return null;
        }
        while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
            if (size == iM) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    public synchronized List m() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    public void n(iwg iwgVar, Object obj) {
        if (iwgVar != null) {
            String str = iwgVar.b;
            if (str.isEmpty() || obj == null) {
                return;
            }
            ra2 ra2Var = iwgVar.a;
            ra2 ra2Var2 = ra2.VALUE;
            ArrayList arrayList = this.b;
            if (ra2Var != ra2Var2 || !(obj instanceof nc20)) {
                arrayList.add(iwgVar);
                arrayList.add(obj);
                return;
            }
            nc20 nc20Var = (nc20) obj;
            switch (q42.b[nc20Var.a().ordinal()]) {
                case 1:
                    n(iwg.a(ra2.STRING, str), (String) nc20Var.b());
                    break;
                case 2:
                    n(iwg.a(ra2.LONG, str), (Long) nc20Var.b());
                    break;
                case 3:
                    n(iwg.a(ra2.DOUBLE, str), (Double) nc20Var.b());
                    break;
                case 4:
                    n(iwg.a(ra2.BOOLEAN, str), (Boolean) nc20Var.b());
                    break;
                case 5:
                    List list = (List) nc20Var.b();
                    if (!list.isEmpty()) {
                        oc20 oc20VarA = ((nc20) list.get(0)).a();
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                switch (q42.b[oc20VarA.ordinal()]) {
                                    case 1:
                                        ra2Var2 = ra2.STRING_ARRAY;
                                        break;
                                    case 2:
                                        ra2Var2 = ra2.LONG_ARRAY;
                                        break;
                                    case 3:
                                        ra2Var2 = ra2.DOUBLE_ARRAY;
                                        break;
                                    case 4:
                                        ra2Var2 = ra2.BOOLEAN_ARRAY;
                                        break;
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        ra2Var2 = ra2.VALUE;
                                        break;
                                    default:
                                        i1f.i(oc20VarA, "Unsupported element type: ");
                                        break;
                                }
                            } else if (((nc20) it.next()).a() != oc20VarA) {
                                ra2Var2 = ra2.VALUE;
                            }
                        }
                    }
                    int i = q42.a[ra2Var2.ordinal()];
                    if (i == 1) {
                        ArrayList arrayList2 = new ArrayList(list.size());
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add((String) ((nc20) it2.next()).b());
                        }
                        n(iwg.a(ra2.STRING_ARRAY, str), arrayList2);
                    } else if (i == 2) {
                        ArrayList arrayList3 = new ArrayList(list.size());
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add((Long) ((nc20) it3.next()).b());
                        }
                        n(iwg.a(ra2.LONG_ARRAY, str), arrayList3);
                    } else if (i == 3) {
                        ArrayList arrayList4 = new ArrayList(list.size());
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add((Double) ((nc20) it4.next()).b());
                        }
                        n(iwg.a(ra2.DOUBLE_ARRAY, str), arrayList4);
                    } else if (i == 4) {
                        ArrayList arrayList5 = new ArrayList(list.size());
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add((Boolean) ((nc20) it5.next()).b());
                        }
                        n(iwg.a(ra2.BOOLEAN_ARRAY, str), arrayList5);
                    } else if (i != 5) {
                        i1f.i(ra2Var2, "Unexpected array attribute type: ");
                    } else {
                        arrayList.add(iwgVar);
                        arrayList.add(nc20Var);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    arrayList.add(iwgVar);
                    arrayList.add(nc20Var);
                    break;
            }
        }
    }

    public void o(String str) {
        str.getClass();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public synchronized boolean p(List list) {
        this.b.clear();
        if (list.size() <= 128) {
            return this.b.addAll(list);
        }
        Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
        return this.b.addAll(list.subList(0, 128));
    }

    public lb1(int i) {
        this.b = new ArrayList(i);
    }

    public /* synthetic */ lb1(ArrayList arrayList) {
        this.b = arrayList;
    }
}
