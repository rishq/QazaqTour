package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xgl implements List, gfh {
    public final /* synthetic */ byte b;
    public final List c;
    public final int d;
    public int e;

    public /* synthetic */ xgl(List list, int i, int i2, byte b) {
        this.b = b;
        this.c = list;
        this.d = i;
        this.e = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.b;
        int i2 = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                list.add(i + i2, obj);
                this.e++;
                break;
            default:
                list.add(i + i2, obj);
                this.e++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.b;
        int i2 = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(i + i2, collection);
                this.e = collection.size() + this.e;
                return collection.size() > 0;
            default:
                list.addAll(i + i2, collection);
                int size = collection.size();
                this.e += size;
                return size > 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.b;
        List list = this.c;
        int i = this.d;
        switch (b) {
            case 0:
                int i2 = this.e - 1;
                if (i <= i2) {
                    while (true) {
                        list.remove(i2);
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
                this.e = i;
                break;
            default:
                int i3 = this.e - 1;
                if (i <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                this.e = i;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.b;
        List list = this.c;
        int i = this.d;
        switch (b) {
            case 0:
                int i2 = this.e;
                while (i < i2) {
                    if (Intrinsics.f(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.e;
                while (i < i3) {
                    if (Intrinsics.f(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.b;
        int i2 = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                kgn.a(i, this);
                break;
            default:
                dil.a(i, this);
                break;
        }
        return list.get(i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.b;
        List list = this.c;
        int i = this.d;
        switch (b) {
            case 0:
                int i2 = this.e;
                for (int i3 = i; i3 < i2; i3++) {
                    if (Intrinsics.f(list.get(i3), obj)) {
                        return i3 - i;
                    }
                }
                return -1;
            default:
                int i4 = this.e;
                for (int i5 = i; i5 < i4; i5++) {
                    if (Intrinsics.f(list.get(i5), obj)) {
                        return i5 - i;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.b) {
            case 0:
                return this.e == this.d;
            default:
                return this.e == this.d;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new vgl(0, this);
            default:
                return new bil(0, this);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        byte b = this.b;
        List list = this.c;
        int i = this.d;
        switch (b) {
            case 0:
                int i2 = this.e - 1;
                if (i > i2) {
                    return -1;
                }
                while (!Intrinsics.f(list.get(i2), obj)) {
                    if (i2 == i) {
                        return -1;
                    }
                    i2--;
                }
                return i2 - i;
            default:
                int i3 = this.e - 1;
                if (i > i3) {
                    return -1;
                }
                while (!Intrinsics.f(list.get(i3), obj)) {
                    if (i3 == i) {
                        return -1;
                    }
                    i3--;
                }
                return i3 - i;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.b) {
            case 0:
                return new vgl(0, this);
            default:
                return new bil(0, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.b;
        int i = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                int i2 = this.e;
                while (i < i2) {
                    if (Intrinsics.f(list.get(i), obj)) {
                        list.remove(i);
                        this.e--;
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.e;
                while (i < i3) {
                    if (Intrinsics.f(list.get(i), obj)) {
                        list.remove(i);
                        this.e--;
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.b) {
            case 0:
                collection.getClass();
                int i = this.e;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                return i != this.e;
            default:
                int i2 = this.e;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                return i2 != this.e;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.b;
        int i = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                collection.getClass();
                int i2 = this.e;
                int i3 = i2 - 1;
                if (i <= i3) {
                    while (true) {
                        if (!collection.contains(list.get(i3))) {
                            list.remove(i3);
                            this.e--;
                        }
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                return i2 != this.e;
            default:
                int i4 = this.e;
                int i5 = i4 - 1;
                if (i <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.e--;
                        }
                        if (i5 != i) {
                            i5--;
                        }
                    }
                }
                return i4 != this.e;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.b;
        int i2 = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                kgn.a(i, this);
                break;
            default:
                dil.a(i, this);
                break;
        }
        return list.set(i + i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.b) {
            case 0:
                i = this.e;
                i2 = this.d;
                break;
            default:
                i = this.e;
                i2 = this.d;
                break;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.b) {
            case 0:
                kgn.b(i, i2, this);
                return new xgl(this, i, i2, (byte) 0);
            default:
                dil.b(i, i2, this);
                return new xgl(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.b) {
            case 0:
                objArr.getClass();
                break;
        }
        return vbh.g0(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.b) {
            case 0:
                break;
        }
        return vbh.f0(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.b) {
            case 0:
                return new vgl(i, this);
            default:
                return new bil(i, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.b;
        List list = this.c;
        switch (b) {
            case 0:
                int i = this.e;
                this.e = i + 1;
                list.add(i, obj);
                break;
            default:
                int i2 = this.e;
                this.e = i2 + 1;
                list.add(i2, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.b;
        List list = this.c;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(this.e, collection);
                this.e = collection.size() + this.e;
                return collection.size() > 0;
            default:
                list.addAll(this.e, collection);
                int size = collection.size();
                this.e += size;
                return size > 0;
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.b;
        int i2 = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                kgn.a(i, this);
                Object objRemove = list.remove(i + i2);
                this.e--;
                return objRemove;
            default:
                dil.a(i, this);
                Object objRemove2 = list.remove(i + i2);
                this.e--;
                return objRemove2;
        }
    }
}
