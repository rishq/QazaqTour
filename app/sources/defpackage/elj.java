package defpackage;

import android.graphics.Rect;
import ch.qos.logback.classic.net.SyslogAppender;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class elj {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;
    public yvw h;
    public qjj i;
    public ArrayList j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public final ivp a = new ivp();
    public final HashSet b = new HashSet();
    public int p = 0;

    public final void a(String str) {
        ygj.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = ib20.c();
        if (fC != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                this.d.put((String) entry.getKey(), ((emj) entry.getValue()).a(this.e / fC));
            }
        }
        this.e = fC;
        return this.d;
    }

    public final nkk d(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            nkk nkkVar = (nkk) this.g.get(i);
            if (nkkVar.a(str)) {
                return nkkVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            sb.append(((rrh) it.next()).a(SyslogAppender.DEFAULT_STACKTRACE_PATTERN));
        }
        return sb.toString();
    }
}
