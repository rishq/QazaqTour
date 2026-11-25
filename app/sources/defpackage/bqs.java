package defpackage;

import com.bumptech.glide.Registry$MissingComponentException;
import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bqs {
    public final p9b a;
    public final yaa b;
    public final phm c;
    public final dvm d;
    public final mpd e;
    public final j3a f;
    public final j3a g;
    public final tab h;
    public final y0j i;
    public final ko40 j;

    public bqs() {
        tab tabVar = new tab();
        tabVar.b = new AtomicReference();
        tabVar.c = new j52(0);
        this.h = tabVar;
        this.i = new y0j();
        ko40 ko40Var = new ko40(new tvq(20), new hw5(), new ga6());
        this.j = ko40Var;
        this.a = new p9b(ko40Var);
        this.b = new yaa();
        this.c = new phm((byte) 14);
        this.d = new dvm((byte) 1);
        this.e = new mpd((byte) 1);
        this.f = new j3a((byte) 2);
        this.g = new j3a((byte) 1);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        phm phmVar = this.c;
        synchronized (phmVar) {
            try {
                ArrayList<String> arrayList2 = new ArrayList((ArrayList) phmVar.c);
                ((ArrayList) phmVar.c).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) phmVar.c).add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        ((ArrayList) phmVar.c).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, uaa uaaVar) {
        yaa yaaVar = this.b;
        synchronized (yaaVar) {
            yaaVar.a.add(new xaa(cls, uaaVar));
        }
    }

    public final void b(Class cls, rat ratVar) {
        dvm dvmVar = this.d;
        synchronized (dvmVar) {
            dvmVar.a.add(new sat(cls, ratVar));
        }
    }

    public final void c(Class cls, Class cls2, v6l v6lVar) {
        p9b p9bVar = this.a;
        synchronized (p9bVar) {
            ((pl40) p9bVar.c).a(cls, cls2, v6lVar);
            ((HashMap) ((kvf) p9bVar.d).b).clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, oat oatVar) {
        phm phmVar = this.c;
        synchronized (phmVar) {
            phmVar.L(str).add(new pat(cls, cls2, oatVar));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        j3a j3aVar = this.g;
        synchronized (j3aVar) {
            arrayList = j3aVar.a;
        }
        if (arrayList.isEmpty()) {
            throw new Registry$MissingComponentException() { // from class: com.bumptech.glide.Registry$NoImageHeaderParserException
            };
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List listUnmodifiableList;
        p9b p9bVar = this.a;
        p9bVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (p9bVar) {
            w6l w6lVar = (w6l) ((HashMap) ((kvf) p9bVar.d).b).get(cls);
            listUnmodifiableList = w6lVar == null ? null : w6lVar.a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(((pl40) p9bVar.c).c(cls));
                if (((w6l) ((HashMap) ((kvf) p9bVar.d).b).put(cls, new w6l(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            u6l u6lVar = (u6l) listUnmodifiableList.get(i);
            if (u6lVar.b(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i);
                    z = false;
                }
                arrayList.add(u6lVar);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new Registry$NoModelLoaderAvailableException("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + obj);
    }

    public final x88 g(Object obj) {
        x88 x88VarB;
        mpd mpdVar = this.e;
        synchronized (mpdVar) {
            try {
                mcj.H(obj);
                w88 w88Var = (w88) ((HashMap) mpdVar.c).get(obj.getClass());
                if (w88Var == null) {
                    for (w88 w88Var2 : ((HashMap) mpdVar.c).values()) {
                        if (w88Var2.a().isAssignableFrom(obj.getClass())) {
                            w88Var = w88Var2;
                            break;
                        }
                    }
                }
                if (w88Var == null) {
                    w88Var = mpd.d;
                }
                x88VarB = w88Var.b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return x88VarB;
    }

    public final void h(w88 w88Var) {
        mpd mpdVar = this.e;
        synchronized (mpdVar) {
            ((HashMap) mpdVar.c).put(w88Var.a(), w88Var);
        }
    }

    public final void i(Class cls, Class cls2, abt abtVar) {
        j3a j3aVar = this.f;
        synchronized (j3aVar) {
            j3aVar.a.add(new yn00(cls, cls2, abtVar));
        }
    }

    public final void j(j3o j3oVar) {
        ArrayList arrayListV;
        p9b p9bVar = this.a;
        synchronized (p9bVar) {
            pl40 pl40Var = (pl40) p9bVar.c;
            synchronized (pl40Var) {
                arrayListV = pl40Var.v();
                pl40Var.a(q0f.class, InputStream.class, j3oVar);
            }
            Iterator it = arrayListV.iterator();
            while (it.hasNext()) {
                ((v6l) it.next()).getClass();
            }
            ((HashMap) ((kvf) p9bVar.d).b).clear();
        }
    }
}
