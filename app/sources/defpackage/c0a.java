package defpackage;

import android.os.Handler;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c0a extends ArrayList {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public c0a(d0a d0aVar, int i) {
        super(i);
        this.c = d0aVar;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                d();
                return super.add(obj);
            default:
                View view = (View) obj;
                view.getClass();
                Iterator it = ((awt) this.c).a.iterator();
                while (it.hasNext()) {
                    f04 f04Var = ((w330) it.next()).a;
                    ((Handler) f04Var.h).post(new hmd(true, f04Var, view));
                }
                return super.add(view);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        switch (this.b) {
            case 0:
                d();
                break;
        }
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        switch (this.b) {
            case 0:
                d();
                super.clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.b) {
            case 1:
                if (obj instanceof View) {
                    return super.contains((View) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    public void d() {
        ((d0a) this.c).f = null;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.b) {
            case 1:
                if (obj instanceof View) {
                    return super.indexOf((View) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.b) {
            case 1:
                if (obj instanceof View) {
                    return super.lastIndexOf((View) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        switch (this.b) {
            case 0:
                d();
                return super.remove(i);
            default:
                Object objRemove = super.remove(i);
                objRemove.getClass();
                View view = (View) objRemove;
                Iterator it = ((awt) this.c).a.iterator();
                while (it.hasNext()) {
                    f04 f04Var = ((w330) it.next()).a;
                    ((Handler) f04Var.h).post(new hmd(false, f04Var, view));
                }
                return view;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        switch (this.b) {
            case 0:
                d();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i, int i2) {
        switch (this.b) {
            case 0:
                d();
                super.removeRange(i, i2);
                break;
            default:
                super.removeRange(i, i2);
                break;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        switch (this.b) {
            case 0:
                d();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        switch (this.b) {
            case 0:
                d();
                break;
        }
        return super.set(i, obj);
    }

    public c0a(awt awtVar) {
        this.c = awtVar;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        switch (this.b) {
            case 0:
                d();
                break;
        }
        return super.addAll(i, collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        switch (this.b) {
            case 0:
                d();
                super.add(i, obj);
                break;
            default:
                super.add(i, obj);
                break;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        switch (this.b) {
            case 0:
                d();
                return super.remove(obj);
            default:
                if (obj instanceof View) {
                    return super.remove((View) obj);
                }
                return false;
        }
    }
}
