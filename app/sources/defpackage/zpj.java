package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class zpj {
    public int b;
    public int c;
    public int d;
    public Object e;

    public zpj(bqj bqjVar) {
        bqjVar.getClass();
        this.e = bqjVar;
        this.c = -1;
        this.d = bqjVar.i;
        c();
    }

    public int a(int i) {
        if (i < this.d) {
            return ((ByteBuffer) this.e).getShort(this.c + i);
        }
        return 0;
    }

    public void b() {
        if (((bqj) this.e).i == this.d) {
            return;
        }
        b31.c();
    }

    public void c() {
        while (true) {
            int i = this.b;
            bqj bqjVar = (bqj) this.e;
            if (i >= bqjVar.g || bqjVar.d[i] >= 0) {
                return;
            } else {
                this.b = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.b < ((bqj) this.e).g;
    }

    public void remove() {
        bqj bqjVar = (bqj) this.e;
        b();
        if (this.c == -1) {
            k530.f("Call next() before removing element from the iterator.");
            return;
        }
        bqjVar.c();
        bqjVar.m(this.c);
        this.c = -1;
        this.d = bqjVar.i;
    }

    public zpj() {
        if (zgx.c == null) {
            zgx.c = new zgx((byte) 5);
        }
    }
}
