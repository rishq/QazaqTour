package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class bl40 {
    public int a;
    public int b;
    public final o160 c;
    public final o160 d;
    public final o160 e;
    public final o160 f;
    public o160 g;
    public short h;
    public final HashMap i;
    public final HashSet j;

    public bl40(t570 t570Var) {
        this.a = t570Var.a;
        this.b = t570Var.b;
        this.c = t570Var.c;
        this.d = t570Var.d;
        this.e = t570Var.e;
        this.f = t570Var.f;
        mk40 mk40Var = mk40.a;
        this.g = t570Var.g;
        this.h = t570Var.h;
        this.j = new HashSet(t570Var.j);
        this.i = new HashMap(t570Var.i);
    }

    public bl40() {
        this.a = Integer.MAX_VALUE;
        this.b = Integer.MAX_VALUE;
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        this.c = g260Var;
        this.d = g260Var;
        this.e = g260Var;
        this.f = g260Var;
        mk40 mk40Var = mk40.a;
        this.g = g260Var;
        this.h = (short) 0;
        this.i = new HashMap();
        this.j = new HashSet();
    }
}
