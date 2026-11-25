package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class awa extends jwa {
    public final /* synthetic */ byte a;

    public /* synthetic */ awa(byte b) {
        this.a = b;
    }

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        List<m4n> listUnmodifiableList;
        g0a g0aVar;
        switch (this.a) {
            case 0:
                return true;
            case 1:
                if (d0aVar2.f() == 0) {
                    listUnmodifiableList = m4n.d;
                } else {
                    List listJ = d0aVar2.j();
                    ArrayList arrayList = new ArrayList(listJ.size());
                    arrayList.addAll(listJ);
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                for (m4n m4nVar : listUnmodifiableList) {
                    if (!(m4nVar instanceof s15) && !(m4nVar instanceof wk9)) {
                        return false;
                    }
                }
                return true;
            case 2:
                d0a d0aVar3 = (d0a) d0aVar2.b;
                return (d0aVar3 == null || (d0aVar3 instanceof sk9) || d0aVar2.E() != 0) ? false : true;
            case 3:
                d0a d0aVar4 = (d0a) d0aVar2.b;
                return (d0aVar4 == null || (d0aVar4 instanceof sk9) || d0aVar2.E() != new g0a(d0aVar4.A()).size() - 1) ? false : true;
            case 4:
                m4n m4nVar2 = d0aVar2.b;
                d0a d0aVar5 = (d0a) m4nVar2;
                if (d0aVar5 != null && !(d0aVar5 instanceof sk9)) {
                    if (m4nVar2 == null) {
                        g0aVar = new g0a(0, (byte) 0);
                    } else {
                        List<d0a> listA = ((d0a) m4nVar2).A();
                        g0a g0aVar2 = new g0a(listA.size() - 1, (byte) 0);
                        for (d0a d0aVar6 : listA) {
                            if (d0aVar6 != d0aVar2) {
                                g0aVar2.add(d0aVar6);
                            }
                        }
                        g0aVar = g0aVar2;
                    }
                    if (g0aVar.isEmpty()) {
                        return true;
                    }
                }
                return false;
            case 5:
                d0a d0aVar7 = (d0a) d0aVar2.b;
                if (d0aVar7 != null && !(d0aVar7 instanceof sk9)) {
                    Iterator<E> it = new g0a(d0aVar7.A()).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (((d0a) it.next()).e.equals(d0aVar2.e)) {
                            i++;
                        }
                    }
                    if (i == 1) {
                        return true;
                    }
                }
                return false;
            case 6:
                if (d0aVar instanceof sk9) {
                    d0aVar = (d0a) d0aVar.A().get(0);
                }
                return d0aVar2 == d0aVar;
            case 7:
                if (d0aVar2 instanceof por) {
                    return true;
                }
                d0aVar2.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (m4n m4nVar3 : d0aVar2.g) {
                    if (m4nVar3 instanceof ony) {
                        arrayList2.add((ony) m4nVar3);
                    }
                }
                for (ony onyVar : Collections.unmodifiableList(arrayList2)) {
                    String str = d0aVar2.e.b;
                    tb20.K(str);
                    HashMap map = c6y.k;
                    c6y c6yVarClone = (c6y) map.get(str);
                    if (c6yVarClone == null) {
                        String strTrim = str.trim();
                        tb20.I(strTrim);
                        String strK = syi.K(strTrim);
                        c6y c6yVar = (c6y) map.get(strK);
                        if (c6yVar == null) {
                            c6yVarClone = new c6y(strTrim);
                            c6yVarClone.d = false;
                        } else if (strTrim.equals(strK)) {
                            c6yVarClone = c6yVar;
                        } else {
                            c6yVarClone = c6yVar.clone();
                            c6yVarClone.b = strTrim;
                        }
                    }
                    por porVar = new por(c6yVarClone, d0aVar2.e(), d0aVar2.d());
                    onyVar.getClass();
                    tb20.K(onyVar.b);
                    m4n m4nVar4 = onyVar.b;
                    m4nVar4.getClass();
                    tb20.H(onyVar.b == m4nVar4);
                    m4n m4nVar5 = porVar.b;
                    if (m4nVar5 != null) {
                        m4nVar5.v(porVar);
                    }
                    int i2 = onyVar.c;
                    m4nVar4.j().set(i2, porVar);
                    porVar.b = m4nVar4;
                    porVar.c = i2;
                    onyVar.b = null;
                    porVar.x(onyVar);
                }
                return false;
            default:
                return d0aVar == d0aVar2;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "*";
            case 1:
                return ":empty";
            case 2:
                return ":first-child";
            case 3:
                return ":last-child";
            case 4:
                return ":only-child";
            case 5:
                return ":only-of-type";
            case 6:
                return ":root";
            case 7:
                return ":matchText";
            default:
                return super.toString();
        }
    }
}
