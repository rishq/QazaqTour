package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jkh {
    public final ArrayList a;

    public jkh(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                new ArrayList();
                q2l.a.getClass();
                List listA = p2l.a();
                ArrayList arrayList = new ArrayList(jz4.q(10, listA));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    ((mch) ((q2l) it.next())).getClass();
                    arrayList.add(new lch());
                }
                break;
        }
    }

    public static String f(jkh jkhVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = jkhVar.a.iterator();
        while (it.hasNext()) {
            arrayList.add(((tur) it.next()).getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public String a(String str) {
        scj.u(str, "Cannot append to null URL");
        String strB = b();
        if (strB.equals("")) {
            return str;
        }
        return cy3.n(coi.n(str), strB, str.indexOf(63) == -1 ? '?' : "&");
    }

    public String b() {
        ArrayList<s2p> arrayList = this.a;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (s2p s2pVar : arrayList) {
            sb.append("&");
            sb.append(qfn.b(s2pVar.b).concat("=").concat(qfn.b(s2pVar.c)));
        }
        return sb.substring(1);
    }

    public boolean c(Class cls) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((tur) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public tur d(Class cls) {
        for (tur turVar : this.a) {
            if (turVar.getClass() == cls) {
                return turVar;
            }
        }
        return null;
    }

    public ArrayList e(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (tur turVar : this.a) {
            if (cls.isAssignableFrom(turVar.getClass())) {
                arrayList.add(turVar);
            }
        }
        return arrayList;
    }

    public jkh(List list, byte b) {
        ArrayList arrayList;
        switch (b) {
            case 3:
                if (list != null) {
                    List list2 = list;
                    arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        arrayList.add(lowerCase);
                    }
                } else {
                    arrayList = null;
                }
                this.a = arrayList;
                break;
            default:
                this.a = new ArrayList(list);
                break;
        }
    }

    public jkh(dd40 dd40Var) {
        this.a = new ArrayList();
        try {
            dd40Var.f();
        } catch (RemoteException e) {
            zvz.U("", e);
        }
        try {
            for (Object obj : dd40Var.h()) {
                hd40 hd40VarB4 = obj instanceof IBinder ? yc40.b4((IBinder) obj) : null;
                if (hd40VarB4 != null) {
                    this.a.add(new sk40(hd40VarB4));
                }
            }
        } catch (RemoteException e2) {
            zvz.U("", e2);
        }
    }
}
