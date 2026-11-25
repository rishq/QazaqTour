package defpackage;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p8i extends m7i {
    public final boolean b;
    public lbc c = new lbc();
    public k7i d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final e6x j;

    public p8i(l8i l8iVar, boolean z) {
        this.b = z;
        k7i k7iVar = k7i.INITIALIZED;
        this.d = k7iVar;
        this.i = new ArrayList();
        this.e = new WeakReference(l8iVar);
        this.j = al6.O(k7iVar);
    }

    @Override // defpackage.m7i
    public final void a(k8i k8iVar) {
        f8i jo8Var;
        l8i l8iVar;
        k8iVar.getClass();
        e("addObserver");
        k7i k7iVar = this.d;
        k7i k7iVar2 = k7i.DESTROYED;
        if (k7iVar != k7iVar2) {
            k7iVar2 = k7i.INITIALIZED;
        }
        k7iVar2.getClass();
        o8i o8iVar = new o8i();
        HashMap map = d9i.a;
        boolean z = k8iVar instanceof f8i;
        boolean z2 = k8iVar instanceof ho8;
        Object obj = null;
        byte b = 0;
        if (z && z2) {
            jo8Var = new jo8((ho8) k8iVar, (f8i) k8iVar, b);
        } else if (z2) {
            jo8Var = new jo8((ho8) k8iVar, obj, b);
        } else if (z) {
            jo8Var = (f8i) k8iVar;
        } else {
            Class<?> cls = k8iVar.getClass();
            if (d9i.b(cls) == 2) {
                Object obj2 = d9i.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    d9i.a((Constructor) list.get(0), k8iVar);
                    throw null;
                }
                int size = list.size();
                che[] cheVarArr = new che[size];
                if (size > 0) {
                    d9i.a((Constructor) list.get(0), k8iVar);
                    throw null;
                }
                jo8Var = new el5(cheVarArr, b);
            } else {
                jo8Var = new jo8(k8iVar);
            }
        }
        o8iVar.b = jo8Var;
        o8iVar.a = k7iVar2;
        lbc lbcVar = this.c;
        egu eguVarD = lbcVar.d(k8iVar);
        if (eguVarD != null) {
            obj = eguVarD.c;
        } else {
            HashMap map2 = lbcVar.f;
            egu eguVar = new egu(k8iVar, o8iVar);
            lbcVar.e++;
            egu eguVar2 = lbcVar.c;
            if (eguVar2 == null) {
                lbcVar.b = eguVar;
                lbcVar.c = eguVar;
            } else {
                eguVar2.d = eguVar;
                eguVar.e = eguVar2;
                lbcVar.c = eguVar;
            }
            map2.put(k8iVar, eguVar);
        }
        if (((o8i) obj) == null && (l8iVar = (l8i) this.e.get()) != null) {
            b = (this.f != 0 || this.g) ? (byte) 1 : (byte) 0;
            k7i k7iVarD = d(k8iVar);
            this.f++;
            while (o8iVar.a.compareTo(k7iVarD) < 0 && this.c.f.containsKey(k8iVar)) {
                k7i k7iVar3 = o8iVar.a;
                ArrayList arrayList = this.i;
                arrayList.add(k7iVar3);
                h7i h7iVar = j7i.Companion;
                k7i k7iVar4 = o8iVar.a;
                h7iVar.getClass();
                j7i j7iVarB = h7i.b(k7iVar4);
                if (j7iVarB == null) {
                    bwm.w(o8iVar.a, "no event up from ");
                    return;
                } else {
                    o8iVar.a(l8iVar, j7iVarB);
                    arrayList.remove(arrayList.size() - 1);
                    k7iVarD = d(k8iVar);
                }
            }
            if (b == 0) {
                i();
            }
            this.f--;
        }
    }

    @Override // defpackage.m7i
    public final k7i b() {
        return this.d;
    }

    @Override // defpackage.m7i
    public final void c(k8i k8iVar) {
        k8iVar.getClass();
        e("removeObserver");
        this.c.f(k8iVar);
    }

    public final k7i d(k8i k8iVar) {
        HashMap map = this.c.f;
        egu eguVar = map.containsKey(k8iVar) ? ((egu) map.get(k8iVar)).e : null;
        k7i k7iVar = eguVar != null ? ((o8i) eguVar.c).a : null;
        ArrayList arrayList = this.i;
        k7i k7iVar2 = arrayList.isEmpty() ? null : (k7i) u.f(1, arrayList);
        k7i k7iVar3 = this.d;
        k7iVar3.getClass();
        if (k7iVar == null || k7iVar.compareTo(k7iVar3) >= 0) {
            k7iVar = k7iVar3;
        }
        return (k7iVar2 == null || k7iVar2.compareTo(k7iVar) >= 0) ? k7iVar : k7iVar2;
    }

    public final void e(String str) {
        if (!this.b || psg.S()) {
            return;
        }
        k530.d(d6e.B("Method ", str, " must be called on the main thread"));
    }

    public final void f(j7i j7iVar) {
        j7iVar.getClass();
        e("handleLifecycleEvent");
        g(j7iVar.getTargetState());
    }

    public final void g(k7i k7iVar) {
        if (this.d == k7iVar) {
            return;
        }
        khg.q((l8i) this.e.get(), this.d, k7iVar);
        this.d = k7iVar;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        i();
        this.g = false;
        if (this.d == k7i.DESTROYED) {
            this.c = new lbc();
        }
    }

    public final void h(k7i k7iVar) {
        k7iVar.getClass();
        e("setCurrentState");
        g(k7iVar);
    }

    public final void i() {
        l8i l8iVar = (l8i) this.e.get();
        if (l8iVar == null) {
            k530.f("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            lbc lbcVar = this.c;
            if (lbcVar.e != 0) {
                egu eguVar = lbcVar.b;
                eguVar.getClass();
                k7i k7iVar = ((o8i) eguVar.c).a;
                egu eguVar2 = this.c.c;
                eguVar2.getClass();
                k7i k7iVar2 = ((o8i) eguVar2.c).a;
                if (k7iVar == k7iVar2 && this.d == k7iVar2) {
                    break;
                }
                this.h = false;
                k7i k7iVar3 = this.d;
                egu eguVar3 = this.c.b;
                eguVar3.getClass();
                int iCompareTo = k7iVar3.compareTo(((o8i) eguVar3.c).a);
                ArrayList arrayList = this.i;
                if (iCompareTo < 0) {
                    lbc lbcVar2 = this.c;
                    dgu dguVar = new dgu(lbcVar2.c, lbcVar2.b, (byte) 1);
                    lbcVar2.d.put(dguVar, Boolean.FALSE);
                    while (dguVar.hasNext() && !this.h) {
                        Map.Entry entry = (Map.Entry) dguVar.next();
                        entry.getClass();
                        k8i k8iVar = (k8i) entry.getKey();
                        o8i o8iVar = (o8i) entry.getValue();
                        while (o8iVar.a.compareTo(this.d) > 0 && !this.h && this.c.f.containsKey(k8iVar)) {
                            h7i h7iVar = j7i.Companion;
                            k7i k7iVar4 = o8iVar.a;
                            h7iVar.getClass();
                            j7i j7iVarA = h7i.a(k7iVar4);
                            if (j7iVarA == null) {
                                bwm.w(o8iVar.a, "no event down from ");
                                return;
                            } else {
                                arrayList.add(j7iVarA.getTargetState());
                                o8iVar.a(l8iVar, j7iVarA);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
                egu eguVar4 = this.c.c;
                if (!this.h && eguVar4 != null && this.d.compareTo(((o8i) eguVar4.c).a) > 0) {
                    lbc lbcVar3 = this.c;
                    lbcVar3.getClass();
                    fgu fguVar = new fgu(lbcVar3);
                    lbcVar3.d.put(fguVar, Boolean.FALSE);
                    while (fguVar.hasNext() && !this.h) {
                        Map.Entry entry2 = (Map.Entry) fguVar.next();
                        k8i k8iVar2 = (k8i) entry2.getKey();
                        o8i o8iVar2 = (o8i) entry2.getValue();
                        while (o8iVar2.a.compareTo(this.d) < 0 && !this.h && this.c.f.containsKey(k8iVar2)) {
                            arrayList.add(o8iVar2.a);
                            h7i h7iVar2 = j7i.Companion;
                            k7i k7iVar5 = o8iVar2.a;
                            h7iVar2.getClass();
                            j7i j7iVarB = h7i.b(k7iVar5);
                            if (j7iVarB == null) {
                                bwm.w(o8iVar2.a, "no event up from ");
                                return;
                            } else {
                                o8iVar2.a(l8iVar, j7iVarB);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.h = false;
        this.j.l(this.d);
    }
}
