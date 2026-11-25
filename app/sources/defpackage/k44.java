package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k44 implements pgn {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ k44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.pgn
    public final void a(Object obj) {
        oy3 oy3Var;
        List list;
        switch (this.a) {
            case 0:
                List list2 = (List) obj;
                if (((AtomicBoolean) ((l44) this.b).g).get() && (oy3Var = (oy3) ((l44) this.b).c) != null) {
                    if (list2 != null) {
                        List list3 = list2;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                        Iterator it = list3.iterator();
                        while (true) {
                            list = arrayList;
                            if (it.hasNext()) {
                                arrayList.add(((h34) it.next()).a());
                            }
                        }
                    } else {
                        list = y9a.b;
                    }
                    try {
                        oy3Var.e(list);
                        LinkedHashSet<String> linkedHashSetA = oy3Var.a();
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, linkedHashSetA));
                        for (String str : linkedHashSetA) {
                            str.getClass();
                            arrayList2.add(new h34(iz4.l(str), null));
                        }
                        l44 l44Var = (l44) this.b;
                        List listM0 = CollectionsKt.M0((List) l44Var.k);
                        if (!arrayList2.equals(listM0)) {
                            List list4 = listM0;
                            Set setQ0 = CollectionsKt.Q0(list4);
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            Set setF = nuv.f(setQ1, setQ0);
                            Set setF2 = nuv.f(setQ0, setQ1);
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList2));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(((h34) it2.next()).a());
                            }
                            try {
                                Iterator it3 = setF2.iterator();
                                while (it3.hasNext()) {
                                    l44Var.g(((h34) it3.next()).a());
                                }
                                p44 p44Var = (p44) l44Var.d;
                                if (p44Var != null) {
                                    chj.D("CameraPresencePrvdr", "Updating CameraRepository...");
                                    p44Var.a(arrayList4);
                                    arrayList3.add(p44Var);
                                    chj.D("CameraPresencePrvdr", "CameraRepository updated successfully.");
                                }
                                if (!((CopyOnWriteArrayList) l44Var.h).isEmpty()) {
                                    chj.D("CameraPresencePrvdr", "Updating " + ((CopyOnWriteArrayList) l44Var.h).size() + " dependent listeners...");
                                    for (jwg jwgVar : (CopyOnWriteArrayList) l44Var.h) {
                                        jwgVar.a(arrayList4);
                                        arrayList3.add(jwgVar);
                                    }
                                }
                                l44Var.k = arrayList2;
                                Iterator it4 = setF.iterator();
                                while (it4.hasNext()) {
                                    l44Var.a(((h34) it4.next()).a());
                                }
                                l44Var.d(setF, setF2);
                                break;
                            } catch (Exception e) {
                                chj.G("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e);
                                ArrayList arrayList5 = new ArrayList(jz4.q(10, list4));
                                Iterator it5 = list4.iterator();
                                while (it5.hasNext()) {
                                    arrayList5.add(((h34) it5.next()).a());
                                }
                                Iterator it6 = new det(arrayList3).iterator();
                                while (true) {
                                    cet cetVar = (cet) it6;
                                    if (!((ListIterator) cetVar.c).hasPrevious()) {
                                        Iterator it7 = setF2.iterator();
                                        while (it7.hasNext()) {
                                            l44Var.a(((h34) it7.next()).a());
                                        }
                                        Iterator it8 = setF.iterator();
                                        while (it8.hasNext()) {
                                            l44Var.g(((h34) it8.next()).a());
                                        }
                                        return;
                                    }
                                    jwg jwgVar2 = (jwg) ((ListIterator) cetVar.c).previous();
                                    try {
                                        jwgVar2.a(arrayList5);
                                    } catch (Exception e2) {
                                        chj.G("CameraPresencePrvdr", "Failed to rollback listener: " + jwgVar2, e2);
                                    }
                                }
                            }
                        }
                    } catch (Exception e3) {
                        chj.G("CameraPresencePrvdr", "CameraFactory failed to update. Triggering refresh.", e3);
                        f04 f04Var = (f04) ((l44) this.b).e;
                        if (f04Var != null) {
                            f04Var.a();
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                ((s96) this.b).accept(obj);
                break;
        }
    }

    @Override // defpackage.pgn
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                th.getClass();
                l44 l44Var = (l44) this.b;
                if (((AtomicBoolean) l44Var.g).get()) {
                    chj.G("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", th);
                    f04 f04Var = (f04) l44Var.e;
                    if (f04Var != null) {
                        f04Var.a();
                    }
                    break;
                }
                break;
            default:
                chj.G("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
                break;
        }
    }
}
