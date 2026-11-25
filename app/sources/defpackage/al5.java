package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class al5 implements cj9, dj9 {
    public sce b;
    public volatile boolean c;

    public static void e(sce sceVar) {
        if (sceVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : (Object[]) sceVar.e) {
            if (obj instanceof cj9) {
                try {
                    ((cj9) obj).dispose();
                } catch (Throwable th) {
                    hvo.K(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw jza.d((Throwable) arrayList.get(0));
        }
    }

    @Override // defpackage.dj9
    public final boolean a(cj9 cj9Var) {
        if (!this.c) {
            synchronized (this) {
                try {
                    if (!this.c) {
                        sce sceVar = this.b;
                        if (sceVar == null) {
                            sceVar = new sce(16);
                            this.b = sceVar;
                        }
                        sceVar.a(cj9Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        cj9Var.dispose();
        return false;
    }

    @Override // defpackage.dj9
    public final boolean b(cj9 cj9Var) {
        if (!c(cj9Var)) {
            return false;
        }
        cj9Var.dispose();
        return true;
    }

    @Override // defpackage.dj9
    public final boolean c(cj9 cj9Var) {
        Object obj;
        cn1.d0(cj9Var, "disposables is null");
        if (this.c) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return false;
                }
                sce sceVar = this.b;
                if (sceVar != null) {
                    Object[] objArr = (Object[]) sceVar.e;
                    int i = sceVar.b;
                    int iHashCode = cj9Var.hashCode() * (-1640531527);
                    int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                    Object obj2 = objArr[i2];
                    if (obj2 != null) {
                        if (obj2.equals(cj9Var)) {
                            sceVar.e(i2, i, objArr);
                        } else {
                            do {
                                i2 = (i2 + 1) & i;
                                obj = objArr[i2];
                                if (obj == null) {
                                }
                            } while (!obj.equals(cj9Var));
                            sceVar.e(i2, i, objArr);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                sce sceVar = this.b;
                this.b = null;
                e(sceVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                sce sceVar = this.b;
                this.b = null;
                e(sceVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c;
    }
}
