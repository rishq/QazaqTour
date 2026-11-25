package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class asx implements zrx, Serializable {
    public transient Object b = new Object();
    public final zrx c;
    public volatile transient boolean d;
    public transient Object e;

    public asx(zrx zrxVar) {
        this.c = zrxVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.b = new Object();
    }

    @Override // defpackage.zrx
    public final Object get() {
        if (!this.d) {
            synchronized (this.b) {
                try {
                    if (!this.d) {
                        Object obj = this.c.get();
                        this.e = obj;
                        this.d = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }

    public final String toString() {
        return cy3.n(new StringBuilder("Suppliers.memoize("), ")", this.d ? cy3.n(new StringBuilder("<supplier that returned "), ">", this.e) : this.c);
    }
}
