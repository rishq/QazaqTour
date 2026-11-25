package defpackage;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yal {
    public zhh[] A;
    public final View b;
    public final int c;
    public k4q[] j;
    public jz1 k;
    public int[] o;
    public double[] p;
    public double[] q;
    public String[] r;
    public int[] s;
    public HashMap x;
    public HashMap y;
    public HashMap z;
    public final Rect a = new Rect();
    public boolean d = false;
    public int e = -1;
    public final lbl f = new lbl();
    public final lbl g = new lbl();
    public final wal h = new wal();
    public final wal i = new wal();
    public float l = Float.NaN;
    public float m = 0.0f;
    public float n = 1.0f;
    public final float[] t = new float[4];
    public final ArrayList u = new ArrayList();
    public final float[] v = new float[1];
    public final ArrayList w = new ArrayList();
    public int B = -1;
    public int C = -1;
    public View D = null;
    public int E = -1;
    public float F = Float.NaN;
    public Interpolator G = null;
    public boolean H = false;

    public yal(View view) {
        this.b = view;
        this.c = view.getId();
        view.getLayoutParams();
    }

    public static void f(Rect rect, Rect rect2, int i, int i2, int i3) {
        if (i == 1) {
            int i4 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i3 - ((rect.height() + i4) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i == 2) {
            int i5 = rect.left + rect.right;
            rect2.left = i2 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i5 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i == 3) {
            int i6 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i6 / 2);
            rect2.top = i3 - ((rect.height() + i6) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i != 4) {
            return;
        }
        int i7 = rect.left + rect.right;
        rect2.left = i2 - ((rect.width() + (rect.bottom + rect.top)) / 2);
        rect2.top = (i7 - rect.height()) / 2;
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    public final float a(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.n;
            if (f3 != 1.0d) {
                float f4 = this.m;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        tx9 tx9Var = this.f.b;
        float f5 = Float.NaN;
        for (lbl lblVar : this.u) {
            tx9 tx9Var2 = lblVar.b;
            if (tx9Var2 != null) {
                float f6 = lblVar.d;
                if (f6 < f) {
                    tx9Var = tx9Var2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = lblVar.d;
                }
            }
        }
        if (tx9Var == null) {
            return f;
        }
        float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
        double d = (f - f2) / f7;
        float fC = (((float) tx9Var.c(d)) * f7) + f2;
        if (fArr != null) {
            fArr[0] = (float) tx9Var.d(d);
        }
        return fC;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final void b(double r24, float[] r26, float[] r27) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yal.b(double, float[], float[]):void");
    }

    public final float c() {
        float[] fArr = new float[2];
        double d = 0.0d;
        double d2 = 0.0d;
        float fHypot = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f = i * 0.01010101f;
            double dC = f;
            lbl lblVar = this.f;
            tx9 tx9Var = lblVar.b;
            float f2 = Float.NaN;
            float f3 = 0.0f;
            for (lbl lblVar2 : this.u) {
                tx9 tx9Var2 = lblVar2.b;
                lbl lblVar3 = lblVar;
                if (tx9Var2 != null) {
                    float f4 = lblVar2.d;
                    if (f4 < f) {
                        f3 = f4;
                        tx9Var = tx9Var2;
                    } else if (Float.isNaN(f2)) {
                        f2 = lblVar2.d;
                    }
                }
                lblVar = lblVar3;
            }
            lbl lblVar4 = lblVar;
            if (tx9Var != null) {
                if (Float.isNaN(f2)) {
                    f2 = 1.0f;
                }
                float f5 = f2 - f3;
                dC = (((float) tx9Var.c((f - f3) / f5)) * f5) + f3;
            }
            this.j[0].O(dC, this.p);
            lblVar4.c(dC, this.o, this.p, fArr, 0);
            if (i > 0) {
                fHypot += (float) Math.hypot(d2 - ((double) fArr[1]), d - ((double) fArr[0]));
            }
            d = fArr[0];
            d2 = fArr[1];
        }
        return fHypot;
    }

    public final boolean d(float f, long j, dhh dhhVar, View view) {
        boolean zD;
        View view2;
        boolean z;
        float f2;
        boolean z2;
        float f3;
        float f4;
        float f5;
        boolean z3;
        View view3 = view;
        kn20 kn20Var = null;
        float fA = a(f, null);
        int i = this.E;
        if (i != -1) {
            float f6 = 1.0f / i;
            float fFloor = ((float) Math.floor(fA / f6)) * f6;
            float f7 = (fA % f6) / f6;
            if (!Float.isNaN(this.F)) {
                f7 = (f7 + this.F) % 1.0f;
            }
            Interpolator interpolator = this.G;
            fA = ((interpolator != null ? interpolator.getInterpolation(f7) : ((double) f7) > 0.5d ? 1.0f : 0.0f) * f6) + fFloor;
        }
        HashMap map = this.y;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((zm20) it.next()).c(view3, fA);
            }
        }
        HashMap map2 = this.x;
        if (map2 != null) {
            kn20 kn20Var2 = null;
            zD = false;
            for (mn20 mn20Var : map2.values()) {
                if (mn20Var instanceof kn20) {
                    kn20Var2 = (kn20) mn20Var;
                } else {
                    zD |= mn20Var.d(fA, j, dhhVar, view3);
                    view3 = view;
                }
            }
            kn20Var = kn20Var2;
        } else {
            zD = false;
        }
        k4q[] k4qVarArr = this.j;
        lbl lblVar = this.f;
        if (k4qVarArr != null) {
            double d = fA;
            k4qVarArr[0].O(d, this.p);
            this.j[0].Q(d, this.q);
            jz1 jz1Var = this.k;
            if (jz1Var != null) {
                double[] dArr = this.p;
                f2 = 0.0f;
                if (dArr.length > 0) {
                    jz1Var.O(d, dArr);
                    this.k.Q(d, this.q);
                }
            } else {
                f2 = 0.0f;
            }
            if (this.H) {
                view2 = view;
                z2 = zD;
                f3 = 2.0f;
            } else {
                int[] iArr = this.o;
                double[] dArr2 = this.p;
                f3 = 2.0f;
                double[] dArr3 = this.q;
                boolean z4 = this.d;
                float f8 = lblVar.f;
                float f9 = lblVar.g;
                float f10 = lblVar.h;
                int i2 = 1;
                float f11 = lblVar.i;
                if (iArr.length != 0) {
                    f4 = f10;
                    if (lblVar.q.length <= iArr[iArr.length - 1]) {
                        int i3 = iArr[iArr.length - 1] + 1;
                        lblVar.q = new double[i3];
                        lblVar.r = new double[i3];
                    }
                } else {
                    f4 = f10;
                }
                Arrays.fill(lblVar.q, Double.NaN);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    double[] dArr4 = lblVar.q;
                    int i5 = iArr[i4];
                    dArr4[i5] = dArr2[i4];
                    lblVar.r[i5] = dArr3[i4];
                }
                float f12 = Float.NaN;
                float f13 = f2;
                float f14 = f13;
                float f15 = f14;
                int i6 = 0;
                float f16 = f4;
                float f17 = f15;
                while (true) {
                    double[] dArr5 = lblVar.q;
                    f5 = f11;
                    if (i6 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i6])) {
                        z3 = zD;
                    } else {
                        float f18 = (float) (Double.isNaN(lblVar.q[i6]) ? 0.0d : lblVar.q[i6] + 0.0d);
                        z3 = zD;
                        float f19 = (float) lblVar.r[i6];
                        if (i6 == i2) {
                            f8 = f18;
                            f13 = f19;
                        } else if (i6 == 2) {
                            f9 = f18;
                            f14 = f19;
                        } else if (i6 != 3) {
                            if (i6 == 4) {
                                f11 = f18;
                                f15 = f19;
                            } else if (i6 == 5) {
                                f12 = f18;
                            }
                            i6++;
                            zD = z3;
                            i2 = 1;
                        } else {
                            f16 = f18;
                            f17 = f19;
                        }
                    }
                    f11 = f5;
                    i6++;
                    zD = z3;
                    i2 = 1;
                }
                z2 = zD;
                yal yalVar = lblVar.n;
                if (yalVar != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    yalVar.b(d, fArr, fArr2);
                    float f20 = fArr[0];
                    float f21 = fArr[1];
                    float f22 = fArr2[0];
                    float f23 = fArr2[1];
                    double d2 = f8;
                    double d3 = f9;
                    float fSin = (float) (((Math.sin(d3) * d2) + ((double) f20)) - ((double) (f16 / 2.0f)));
                    float fCos = (float) ((((double) f21) - (Math.cos(d3) * d2)) - ((double) (f5 / 2.0f)));
                    double d4 = f13;
                    double d5 = f14;
                    float fCos2 = (float) ((Math.cos(d3) * d2 * d5) + (Math.sin(d3) * d4) + ((double) f22));
                    float fSin2 = (float) ((Math.sin(d3) * d2 * d5) + (((double) f23) - (Math.cos(d3) * d4)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = fCos2;
                        dArr3[1] = fSin2;
                    }
                    if (Float.isNaN(f12)) {
                        view2 = view;
                    } else {
                        double degrees = Math.toDegrees(Math.atan2(fSin2, fCos2));
                        view2 = view;
                        view2.setRotation((float) (degrees + ((double) f12)));
                    }
                    f8 = fSin;
                    f9 = fCos;
                } else {
                    view2 = view;
                    if (!Float.isNaN(f12)) {
                        view2.setRotation(f12 + ((float) Math.toDegrees(Math.atan2((f15 / 2.0f) + f14, (f17 / 2.0f) + f13))) + f2);
                    }
                }
                float f24 = f8 + 0.5f;
                int i7 = (int) f24;
                float f25 = f9 + 0.5f;
                int i8 = (int) f25;
                int i9 = (int) (f24 + f16);
                int i10 = (int) (f25 + f5);
                int i11 = i9 - i7;
                int i12 = i10 - i8;
                if (i11 != view2.getMeasuredWidth() || i12 != view2.getMeasuredHeight() || z4) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(i11, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(i12, Pow2.MAX_POW2));
                }
                view2.layout(i7, i8, i9, i10);
                this.d = false;
            }
            if (this.C != -1) {
                View viewFindViewById = this.D;
                if (viewFindViewById == null) {
                    viewFindViewById = ((View) view2.getParent()).findViewById(this.C);
                    this.D = viewFindViewById;
                }
                if (viewFindViewById != null) {
                    float bottom = (this.D.getBottom() + viewFindViewById.getTop()) / f3;
                    float right = (this.D.getRight() + this.D.getLeft()) / f3;
                    if (view2.getRight() - view2.getLeft() > 0 && view2.getBottom() - view2.getTop() > 0) {
                        float left = right - view2.getLeft();
                        float top = bottom - view2.getTop();
                        view2.setPivotX(left);
                        view2.setPivotY(top);
                    }
                }
            }
            HashMap map3 = this.y;
            if (map3 != null) {
                for (zm20 zm20Var : map3.values()) {
                    if (zm20Var instanceof xm20) {
                        double[] dArr6 = this.q;
                        if (dArr6.length > 1) {
                            view2.setRotation(((xm20) zm20Var).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (kn20Var != 0) {
                double[] dArr7 = this.q;
                double d6 = dArr7[0];
                double d7 = dArr7[1];
                kn20 kn20Var3 = kn20Var;
                view2.setRotation(kn20Var3.b(fA, j, dhhVar, view2) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
                z = z2 | kn20Var3.h;
            } else {
                z = z2;
            }
            int i13 = 1;
            while (true) {
                k4q[] k4qVarArr2 = this.j;
                if (i13 >= k4qVarArr2.length) {
                    break;
                }
                k4q k4qVar = k4qVarArr2[i13];
                float[] fArr3 = this.t;
                k4qVar.P(d, fArr3);
                c0f.L((l76) lblVar.o.get(this.r[i13 - 1]), view2, fArr3);
                i13++;
            }
            wal walVar = this.h;
            if (walVar.c == 0) {
                if (fA <= f2) {
                    view2.setVisibility(walVar.d);
                } else {
                    int i14 = this.i.d;
                    if (fA >= 1065353216) {
                        view2.setVisibility(i14);
                    } else if (i14 != walVar.d) {
                        view2.setVisibility(0);
                    }
                }
            }
            if (this.A != null) {
                int i15 = 0;
                while (true) {
                    zhh[] zhhVarArr = this.A;
                    if (i15 >= zhhVarArr.length) {
                        break;
                    }
                    zhhVarArr[i15].g(view2, fA);
                    i15++;
                }
            }
        } else {
            view2 = view;
            boolean z5 = zD;
            float f26 = lblVar.f;
            lbl lblVar2 = this.g;
            float fA2 = u.a(lblVar2.f, f26, fA, f26);
            float f27 = lblVar.g;
            float fA3 = u.a(lblVar2.g, f27, fA, f27);
            float f28 = lblVar.h;
            float f29 = lblVar2.h;
            float fA4 = u.a(f29, f28, fA, f28);
            float f30 = lblVar.i;
            float f31 = lblVar2.i;
            float f32 = fA2 + 0.5f;
            int i16 = (int) f32;
            float f33 = fA3 + 0.5f;
            int i17 = (int) f33;
            int i18 = (int) (f32 + fA4);
            int iA = (int) (f33 + u.a(f31, f30, fA, f30));
            int i19 = i18 - i16;
            int i20 = iA - i17;
            if (f29 != f28 || f31 != f30 || this.d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i19, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(i20, Pow2.MAX_POW2));
                this.d = false;
            }
            view2.layout(i16, i17, i18, iA);
            z = z5;
        }
        HashMap map4 = this.z;
        if (map4 != null) {
            for (yl20 yl20Var : map4.values()) {
                if (yl20Var instanceof wl20) {
                    double[] dArr8 = this.q;
                    view2.setRotation(((wl20) yl20Var).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    yl20Var.d(view2, fA);
                }
            }
        }
        return z;
    }

    public final void e(lbl lblVar) {
        View view = this.b;
        lblVar.d((int) view.getX(), (int) view.getY(), view.getWidth(), view.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:281:0x082c A[PHI: r1 r11 r12
  0x082c: PHI (r1v67 java.lang.String) = (r1v64 java.lang.String), (r1v65 java.lang.String), (r1v66 java.lang.String), (r1v69 java.lang.String) binds: [B:280:0x082a, B:276:0x07fd, B:271:0x07cb, B:267:0x07b8] A[DONT_GENERATE, DONT_INLINE]
  0x082c: PHI (r11v38 java.lang.String) = (r11v35 java.lang.String), (r11v36 java.lang.String), (r11v37 java.lang.String), (r11v40 java.lang.String) binds: [B:280:0x082a, B:276:0x07fd, B:271:0x07cb, B:267:0x07b8] A[DONT_GENERATE, DONT_INLINE]
  0x082c: PHI (r12v25 java.lang.String) = (r12v22 java.lang.String), (r12v23 java.lang.String), (r12v24 java.lang.String), (r12v27 java.lang.String) binds: [B:280:0x082a, B:276:0x07fd, B:271:0x07cb, B:267:0x07b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:383:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:452:0x0d0e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:434:0x0c91. Please report as an issue. */
    public final void g(int i, int i2, long j) {
        lbl lblVar;
        ArrayList arrayList;
        wal walVar;
        HashSet hashSet;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        HashSet hashSet2;
        HashSet<String> hashSet3;
        Object obj;
        Object obj2;
        String str6;
        lbl lblVar2;
        lbl lblVar3;
        ArrayList arrayList2;
        Object obj3;
        String str7;
        int i3;
        String str8;
        int i4;
        l76 l76Var;
        HashSet hashSet4;
        String str9;
        HashMap map;
        Iterator it;
        String str10;
        Object obj4;
        Object obj5;
        byte b;
        byte b2;
        mn20 in20Var;
        jn20 jn20Var;
        mn20 mn20Var;
        l76 l76Var2;
        Integer num;
        HashSet hashSet5;
        String str11;
        String str12;
        String str13;
        String str14;
        HashSet hashSet6;
        String str15;
        ArrayList arrayList3;
        Object obj6;
        Iterator it2;
        String str16;
        HashSet hashSet7;
        Object obj7;
        lbl lblVar4;
        Object obj8;
        lbl lblVar5;
        Object obj9;
        byte b3;
        byte b4;
        byte b5;
        Object obj10;
        zm20 vm20Var;
        l76 l76Var3;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        float fMin;
        float fA;
        new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        HashSet hashSet10 = new HashSet();
        HashMap map2 = new HashMap();
        int i5 = this.B;
        lbl lblVar6 = this.f;
        if (i5 != -1) {
            lblVar6.k = i5;
        }
        wal walVar2 = this.h;
        float f = walVar2.f;
        wal walVar3 = this.i;
        if (wal.b(f, walVar3.f)) {
            hashSet9.add("alpha");
        }
        String str22 = "elevation";
        if (wal.b(walVar2.g, walVar3.g)) {
            hashSet9.add("elevation");
        }
        int i6 = walVar2.d;
        int i7 = walVar3.d;
        if (i6 != i7 && walVar2.c == 0 && (i6 == 0 || i7 == 0)) {
            hashSet9.add("alpha");
        }
        String str23 = "rotation";
        if (wal.b(walVar2.h, walVar3.h)) {
            hashSet9.add("rotation");
        }
        String str24 = "transitionPathRotate";
        if (!Float.isNaN(walVar2.q) || !Float.isNaN(walVar3.q)) {
            hashSet9.add("transitionPathRotate");
        }
        if (!Float.isNaN(walVar2.r) || !Float.isNaN(walVar3.r)) {
            hashSet9.add("progress");
        }
        if (wal.b(walVar2.i, walVar3.i)) {
            hashSet9.add("rotationX");
        }
        if (wal.b(walVar2.b, walVar3.b)) {
            hashSet9.add("rotationY");
        }
        Object obj11 = "rotationX";
        if (wal.b(walVar2.l, walVar3.l)) {
            hashSet9.add("transformPivotX");
        }
        if (wal.b(walVar2.m, walVar3.m)) {
            hashSet9.add("transformPivotY");
        }
        String str25 = "scaleX";
        if (wal.b(walVar2.j, walVar3.j)) {
            hashSet9.add("scaleX");
        }
        Object obj12 = "rotationY";
        String str26 = "scaleY";
        if (wal.b(walVar2.k, walVar3.k)) {
            hashSet9.add("scaleY");
        }
        Object obj13 = "progress";
        if (wal.b(walVar2.n, walVar3.n)) {
            hashSet9.add("translationX");
        }
        Object obj14 = "translationX";
        String str27 = "translationY";
        if (wal.b(walVar2.o, walVar3.o)) {
            hashSet9.add("translationY");
        }
        if (wal.b(walVar2.p, walVar3.p)) {
            hashSet9.add("translationZ");
        }
        ArrayList<vgh> arrayList4 = this.w;
        Iterator it3 = arrayList4.iterator();
        ArrayList arrayList5 = null;
        while (true) {
            boolean zHasNext = it3.hasNext();
            lblVar = this.g;
            Iterator it4 = it3;
            arrayList = this.u;
            walVar = walVar3;
            if (!zHasNext) {
                break;
            }
            vgh vghVar = (vgh) it4.next();
            String str28 = str27;
            if (vghVar instanceof uhh) {
                uhh uhhVar = (uhh) vghVar;
                lbl lblVar7 = new lbl();
                str21 = str25;
                lblVar7.c = 0;
                lblVar7.j = Float.NaN;
                lblVar7.k = -1;
                lblVar7.l = -1;
                lblVar7.m = Float.NaN;
                lblVar7.n = null;
                lblVar7.o = new LinkedHashMap();
                lblVar7.p = 0;
                str17 = str26;
                lblVar7.q = new double[18];
                lblVar7.r = new double[18];
                if (lblVar6.l != -1) {
                    float f2 = uhhVar.a / 100.0f;
                    lblVar7.d = f2;
                    lblVar7.c = uhhVar.i;
                    lblVar7.p = uhhVar.n;
                    float f3 = Float.isNaN(uhhVar.j) ? f2 : uhhVar.j;
                    str19 = str23;
                    float f4 = Float.isNaN(uhhVar.k) ? f2 : uhhVar.k;
                    str18 = str22;
                    float f5 = lblVar.h;
                    float f6 = lblVar6.h;
                    float f7 = f5 - f6;
                    float f8 = lblVar.i;
                    float f9 = lblVar6.i;
                    lblVar7.e = lblVar7.d;
                    lblVar7.h = (int) ((f7 * f3) + f6);
                    lblVar7.i = (int) (((f8 - f9) * f4) + f9);
                    int i8 = uhhVar.n;
                    str20 = str24;
                    float f10 = uhhVar.l;
                    if (i8 != 2) {
                        float f11 = Float.isNaN(f10) ? f2 : uhhVar.l;
                        float f12 = lblVar.f;
                        float f13 = lblVar6.f;
                        lblVar7.f = u.a(f12, f13, f11, f13);
                        if (!Float.isNaN(uhhVar.m)) {
                            f2 = uhhVar.m;
                        }
                        float f14 = lblVar.g;
                        float f15 = lblVar6.g;
                        lblVar7.g = u.a(f14, f15, f2, f15);
                    } else {
                        if (Float.isNaN(f10)) {
                            float f16 = lblVar.f;
                            float f17 = lblVar6.f;
                            fMin = u.a(f16, f17, f2, f17);
                        } else {
                            fMin = uhhVar.l * Math.min(f4, f3);
                        }
                        lblVar7.f = fMin;
                        if (Float.isNaN(uhhVar.m)) {
                            float f18 = lblVar.g;
                            float f19 = lblVar6.g;
                            fA = u.a(f18, f19, f2, f19);
                        } else {
                            fA = uhhVar.m;
                        }
                        lblVar7.g = fA;
                    }
                    lblVar7.l = lblVar6.l;
                    lblVar7.b = tx9.e(uhhVar.g);
                    lblVar7.k = uhhVar.h;
                } else {
                    str18 = str22;
                    str19 = str23;
                    str20 = str24;
                    int i9 = uhhVar.n;
                    int i10 = uhhVar.a;
                    if (i9 == 1) {
                        float f20 = i10 / 100.0f;
                        lblVar7.d = f20;
                        lblVar7.c = uhhVar.i;
                        float f21 = Float.isNaN(uhhVar.j) ? f20 : uhhVar.j;
                        float f22 = Float.isNaN(uhhVar.k) ? f20 : uhhVar.k;
                        float f23 = lblVar.h - lblVar6.h;
                        float f24 = f20;
                        float f25 = lblVar.i - lblVar6.i;
                        lblVar7.e = lblVar7.d;
                        if (!Float.isNaN(uhhVar.l)) {
                            f24 = uhhVar.l;
                        }
                        float f26 = lblVar6.f;
                        float f27 = lblVar6.h;
                        float f28 = (f27 / 2.0f) + f26;
                        float f29 = lblVar6.g;
                        float f30 = lblVar6.i;
                        float f31 = (f30 / 2.0f) + f29;
                        float f32 = ((lblVar.h / 2.0f) + lblVar.f) - f28;
                        float f33 = ((lblVar.i / 2.0f) + lblVar.g) - f31;
                        float f34 = f32 * f24;
                        float f35 = f23 * f21;
                        float f36 = f35 / 2.0f;
                        lblVar7.f = (int) ((f26 + f34) - f36);
                        float f37 = f24 * f33;
                        float f38 = f25 * f22;
                        float f39 = f38 / 2.0f;
                        lblVar7.g = (int) ((f29 + f37) - f39);
                        lblVar7.h = (int) (f27 + f35);
                        lblVar7.i = (int) (f30 + f38);
                        float f40 = Float.isNaN(uhhVar.m) ? 0.0f : uhhVar.m;
                        lblVar7.p = 1;
                        float f41 = (int) ((lblVar6.f + f34) - f36);
                        float f42 = (int) ((lblVar6.g + f37) - f39);
                        lblVar7.f = f41 + ((-f33) * f40);
                        lblVar7.g = f42 + (f32 * f40);
                        lblVar7.l = lblVar7.l;
                        lblVar7.b = tx9.e(uhhVar.g);
                        lblVar7.k = uhhVar.h;
                    } else if (i9 == 2) {
                        float f43 = i10 / 100.0f;
                        lblVar7.d = f43;
                        lblVar7.c = uhhVar.i;
                        float f44 = Float.isNaN(uhhVar.j) ? f43 : uhhVar.j;
                        float f45 = Float.isNaN(uhhVar.k) ? f43 : uhhVar.k;
                        float f46 = lblVar.h;
                        float f47 = lblVar6.h;
                        float f48 = f46 - f47;
                        float f49 = lblVar.i;
                        float f50 = lblVar6.i;
                        float f51 = f49 - f50;
                        lblVar7.e = lblVar7.d;
                        float f52 = lblVar6.f;
                        float f53 = (f47 / 2.0f) + f52;
                        float f54 = lblVar6.g;
                        float f55 = (f46 / 2.0f) + lblVar.f;
                        float f56 = ((f49 / 2.0f) + lblVar.g) - ((f50 / 2.0f) + f54);
                        float f57 = f48 * f44;
                        lblVar7.f = (int) ((((f55 - f53) * f43) + f52) - (f57 / 2.0f));
                        float f58 = f51 * f45;
                        lblVar7.g = (int) (((f56 * f43) + f54) - (f58 / 2.0f));
                        lblVar7.h = (int) (f47 + f57);
                        lblVar7.i = (int) (f50 + f58);
                        lblVar7.p = 2;
                        if (!Float.isNaN(uhhVar.l)) {
                            lblVar7.f = (int) (uhhVar.l * (i - ((int) lblVar7.h)));
                        }
                        if (!Float.isNaN(uhhVar.m)) {
                            lblVar7.g = (int) (uhhVar.m * (i2 - ((int) lblVar7.i)));
                        }
                        lblVar7.l = lblVar7.l;
                        lblVar7.b = tx9.e(uhhVar.g);
                        lblVar7.k = uhhVar.h;
                    } else if (i9 != 3) {
                        float f59 = i10 / 100.0f;
                        lblVar7.d = f59;
                        lblVar7.c = uhhVar.i;
                        float f60 = Float.isNaN(uhhVar.j) ? f59 : uhhVar.j;
                        float f61 = Float.isNaN(uhhVar.k) ? f59 : uhhVar.k;
                        float f62 = lblVar.h;
                        float f63 = lblVar6.h;
                        float f64 = f62 - f63;
                        float f65 = f59;
                        float f66 = lblVar.i;
                        float f67 = lblVar6.i;
                        float f68 = f66 - f67;
                        lblVar7.e = lblVar7.d;
                        float f69 = lblVar6.f;
                        float f70 = (f63 / 2.0f) + f69;
                        float f71 = lblVar6.g;
                        float f72 = ((f62 / 2.0f) + lblVar.f) - f70;
                        float f73 = ((f66 / 2.0f) + lblVar.g) - ((f67 / 2.0f) + f71);
                        float f74 = f64 * f60;
                        float f75 = f74 / 2.0f;
                        lblVar7.f = (int) (((f72 * f65) + f69) - f75);
                        float f76 = f68 * f61;
                        float f77 = f76 / 2.0f;
                        lblVar7.g = (int) (((f73 * f65) + f71) - f77);
                        lblVar7.h = (int) (f63 + f74);
                        lblVar7.i = (int) (f67 + f76);
                        float f78 = Float.isNaN(uhhVar.l) ? f65 : uhhVar.l;
                        float f79 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                        float f80 = f78;
                        if (!Float.isNaN(uhhVar.m)) {
                            f65 = uhhVar.m;
                        }
                        float f81 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                        lblVar7.p = 0;
                        lblVar7.f = (int) (((f81 * f73) + ((f80 * f72) + lblVar6.f)) - f75);
                        lblVar7.g = (int) (((f73 * f65) + ((f72 * f79) + lblVar6.g)) - f77);
                        lblVar7.b = tx9.e(uhhVar.g);
                        lblVar7.k = uhhVar.h;
                    } else {
                        float f82 = i10 / 100.0f;
                        lblVar7.d = f82;
                        lblVar7.c = uhhVar.i;
                        float f83 = Float.isNaN(uhhVar.j) ? f82 : uhhVar.j;
                        float f84 = Float.isNaN(uhhVar.k) ? f82 : uhhVar.k;
                        float f85 = lblVar.h;
                        float f86 = lblVar6.h;
                        float f87 = f85 - f86;
                        float f88 = lblVar.i;
                        float f89 = lblVar6.i;
                        float f90 = f88 - f89;
                        lblVar7.e = lblVar7.d;
                        float f91 = lblVar6.f;
                        float f92 = (f86 / 2.0f) + f91;
                        float f93 = lblVar6.g;
                        float f94 = (f89 / 2.0f) + f93;
                        float f95 = (f85 / 2.0f) + lblVar.f;
                        float f96 = (f88 / 2.0f) + lblVar.g;
                        if (f92 > f95) {
                            f92 = f95;
                            f95 = f92;
                        }
                        if (f94 <= f96) {
                            f94 = f96;
                            f96 = f94;
                        }
                        float f97 = f95 - f92;
                        float f98 = f94 - f96;
                        float f99 = f87 * f83;
                        float f100 = f99 / 2.0f;
                        lblVar7.f = (int) (((f97 * f82) + f91) - f100);
                        float f101 = f90 * f84;
                        float f102 = f101 / 2.0f;
                        lblVar7.g = (int) (((f98 * f82) + f93) - f102);
                        lblVar7.h = (int) (f86 + f99);
                        lblVar7.i = (int) (f89 + f101);
                        float f103 = Float.isNaN(uhhVar.l) ? f82 : uhhVar.l;
                        float f104 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                        float f105 = Float.isNaN(uhhVar.m) ? f82 : uhhVar.m;
                        float f106 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                        lblVar7.p = 0;
                        lblVar7.f = (int) (((f106 * f98) + ((f103 * f97) + lblVar6.f)) - f100);
                        lblVar7.g = (int) (((f98 * f105) + ((f97 * f104) + lblVar6.g)) - f102);
                        lblVar7.b = tx9.e(uhhVar.g);
                        lblVar7.k = uhhVar.h;
                    }
                }
                int iBinarySearch = Collections.binarySearch(arrayList, lblVar7);
                if (iBinarySearch == 0) {
                    Log.e("MotionController", " KeyPath position \"" + lblVar7.e + "\" outside of range");
                }
                arrayList.add((-iBinarySearch) - 1, lblVar7);
                int i11 = uhhVar.f;
                if (i11 != -1) {
                    this.e = i11;
                }
            } else {
                str17 = str26;
                str18 = str22;
                str19 = str23;
                str20 = str24;
                str21 = str25;
                if (vghVar instanceof ghh) {
                    vghVar.d(hashSet10);
                } else {
                    if (vghVar instanceof xhh) {
                        vghVar.d(hashSet8);
                    } else if (vghVar instanceof zhh) {
                        ArrayList arrayList6 = arrayList5;
                        ArrayList arrayList7 = arrayList6 == null ? new ArrayList() : arrayList6;
                        arrayList7.add((zhh) vghVar);
                        arrayList5 = arrayList7;
                    } else {
                        vghVar.f(map2);
                        vghVar.d(hashSet9);
                        arrayList5 = arrayList5;
                    }
                    str27 = str28;
                    it3 = it4;
                    walVar3 = walVar;
                    str25 = str21;
                    str26 = str17;
                    str23 = str19;
                    str22 = str18;
                    str24 = str20;
                }
            }
            arrayList5 = arrayList5;
            str27 = str28;
            it3 = it4;
            walVar3 = walVar;
            str25 = str21;
            str26 = str17;
            str23 = str19;
            str22 = str18;
            str24 = str20;
        }
        String str29 = str26;
        String str30 = str22;
        String str31 = str23;
        String str32 = str24;
        String str33 = str27;
        String str34 = str25;
        ArrayList arrayList8 = arrayList5;
        if (arrayList8 != null) {
            this.A = (zhh[]) arrayList8.toArray(new zhh[0]);
        }
        String str35 = "CUSTOM,";
        if (hashSet9.isEmpty()) {
            hashSet = hashSet8;
            str = str33;
            str2 = str29;
            str3 = str31;
            str4 = str30;
            str5 = str32;
            hashSet2 = hashSet9;
            hashSet3 = hashSet10;
            obj = obj12;
            obj2 = obj14;
            str6 = str34;
            lblVar2 = lblVar;
            lblVar3 = lblVar6;
            arrayList2 = arrayList;
            obj3 = obj13;
        } else {
            this.y = new HashMap();
            Iterator it5 = hashSet9.iterator();
            while (it5.hasNext()) {
                String str36 = (String) it5.next();
                if (!str36.startsWith("CUSTOM,")) {
                    hashSet5 = hashSet8;
                    switch (str36.hashCode()) {
                        case -1249320806:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            lblVar4 = lblVar6;
                            obj8 = obj12;
                            lblVar5 = lblVar;
                            obj9 = obj11;
                            b3 = str36.equals(obj9) ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            lblVar4 = lblVar6;
                            obj8 = obj12;
                            if (str36.equals(obj8)) {
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 1;
                            } else {
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -1225497657:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            if (str36.equals(obj7)) {
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 2;
                            } else {
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -1225497656:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            if (str36.equals(str16)) {
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 3;
                            } else {
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -1225497655:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            if (str36.equals("translationZ")) {
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 4;
                            } else {
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -1001078227:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            if (str36.equals(obj6)) {
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 5;
                            } else {
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -908189618:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            if (str36.equals(str15)) {
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 6;
                            } else {
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -908189617:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            if (str36.equals(str11)) {
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 7;
                            } else {
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -797520672:
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            if (str36.equals("waveVariesBy")) {
                                str11 = str29;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 8;
                            } else {
                                str11 = str29;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -760884510:
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            if (str36.equals("transformPivotX")) {
                                str11 = str29;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 9;
                            } else {
                                str11 = str29;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case -760884509:
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            if (str36.equals("transformPivotY")) {
                                b4 = 10;
                                String str37 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = b4;
                                str11 = str29;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str37;
                            }
                            str11 = str29;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            lblVar4 = lblVar6;
                            obj8 = obj12;
                            lblVar5 = lblVar;
                            obj9 = obj11;
                            break;
                        case -40300674:
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            if (str36.equals(str12)) {
                                b4 = 11;
                                String str38 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = b4;
                                str11 = str29;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str38;
                            }
                            str11 = str29;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            lblVar4 = lblVar6;
                            obj8 = obj12;
                            lblVar5 = lblVar;
                            obj9 = obj11;
                            break;
                        case -4379043:
                            str13 = str30;
                            str14 = str32;
                            if (str36.equals(str13)) {
                                str11 = str29;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 12;
                                str12 = str31;
                            } else {
                                str11 = str29;
                                str12 = str31;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case 37232917:
                            str14 = str32;
                            if (str36.equals(str14)) {
                                str11 = str29;
                                str12 = str31;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = 13;
                                str13 = str30;
                            } else {
                                str11 = str29;
                                str12 = str31;
                                str13 = str30;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                            }
                            break;
                        case 92909918:
                            if (str36.equals("alpha")) {
                                b5 = 14;
                                str11 = str29;
                                str12 = str31;
                                str13 = str30;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = b5;
                                str14 = str32;
                            }
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            lblVar4 = lblVar6;
                            obj8 = obj12;
                            lblVar5 = lblVar;
                            obj9 = obj11;
                            break;
                        case 156108012:
                            if (str36.equals("waveOffset")) {
                                b5 = 15;
                                str11 = str29;
                                str12 = str31;
                                str13 = str30;
                                hashSet6 = hashSet10;
                                str15 = str34;
                                arrayList3 = arrayList;
                                obj6 = obj13;
                                it2 = it5;
                                str16 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj14;
                                lblVar4 = lblVar6;
                                obj8 = obj12;
                                lblVar5 = lblVar;
                                obj9 = obj11;
                                b3 = b5;
                                str14 = str32;
                            }
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            lblVar4 = lblVar6;
                            obj8 = obj12;
                            lblVar5 = lblVar;
                            obj9 = obj11;
                            break;
                        default:
                            str11 = str29;
                            str12 = str31;
                            str13 = str30;
                            str14 = str32;
                            hashSet6 = hashSet10;
                            str15 = str34;
                            arrayList3 = arrayList;
                            obj6 = obj13;
                            it2 = it5;
                            str16 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj14;
                            lblVar4 = lblVar6;
                            obj8 = obj12;
                            lblVar5 = lblVar;
                            obj9 = obj11;
                            break;
                    }
                    switch (b3) {
                        case 0:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 5);
                            break;
                        case 1:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 6);
                            break;
                        case 2:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 9);
                            break;
                        case 3:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 10);
                            break;
                        case 4:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 11);
                            break;
                        case 5:
                            obj11 = obj9;
                            obj10 = obj8;
                            ym20 ym20Var = new ym20();
                            ym20Var.f = false;
                            vm20Var = ym20Var;
                            break;
                        case 6:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 7);
                            break;
                        case 7:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 8);
                            break;
                        case 8:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 0);
                            break;
                        case 9:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 2);
                            break;
                        case 10:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 3);
                            break;
                        case 11:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 4);
                            break;
                        case 12:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 1);
                            break;
                        case 13:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new xm20();
                            break;
                        case 14:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 0);
                            break;
                        case 15:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = new vm20((byte) 0);
                            break;
                        default:
                            obj11 = obj9;
                            obj10 = obj8;
                            vm20Var = null;
                            break;
                    }
                } else {
                    SparseArray sparseArray = new SparseArray();
                    String str39 = str36.split(",")[1];
                    for (vgh vghVar2 : arrayList4) {
                        HashSet hashSet11 = hashSet8;
                        HashMap map3 = vghVar2.e;
                        if (map3 != null && (l76Var3 = (l76) map3.get(str39)) != null) {
                            sparseArray.append(vghVar2.a, l76Var3);
                        }
                        hashSet8 = hashSet11;
                    }
                    hashSet5 = hashSet8;
                    wm20 wm20Var = new wm20();
                    String str40 = str36.split(",")[1];
                    wm20Var.f = sparseArray;
                    str11 = str29;
                    str12 = str31;
                    str13 = str30;
                    hashSet6 = hashSet10;
                    obj10 = obj12;
                    str15 = str34;
                    lblVar5 = lblVar;
                    arrayList3 = arrayList;
                    obj6 = obj13;
                    vm20Var = wm20Var;
                    it2 = it5;
                    str16 = str33;
                    str14 = str32;
                    hashSet7 = hashSet9;
                    obj7 = obj14;
                    lblVar4 = lblVar6;
                }
                if (vm20Var != null) {
                    vm20Var.e = str36;
                    this.y.put(str36, vm20Var);
                }
                str32 = str14;
                str30 = str13;
                lblVar = lblVar5;
                lblVar6 = lblVar4;
                obj12 = obj10;
                hashSet8 = hashSet5;
                obj14 = obj7;
                str31 = str12;
                hashSet9 = hashSet7;
                str33 = str16;
                it5 = it2;
                obj13 = obj6;
                arrayList = arrayList3;
                str34 = str15;
                hashSet10 = hashSet6;
                str29 = str11;
            }
            hashSet = hashSet8;
            str = str33;
            str2 = str29;
            str3 = str31;
            str4 = str30;
            str5 = str32;
            hashSet2 = hashSet9;
            hashSet3 = hashSet10;
            obj = obj12;
            obj2 = obj14;
            str6 = str34;
            lblVar2 = lblVar;
            lblVar3 = lblVar6;
            arrayList2 = arrayList;
            obj3 = obj13;
            for (vgh vghVar3 : arrayList4) {
                if (vghVar3 instanceof chh) {
                    vghVar3.a(this.y);
                }
            }
            walVar2.a(this.y, 0);
            walVar.a(this.y, 100);
            Iterator it6 = this.y.keySet().iterator();
            while (it6.hasNext()) {
                String str41 = (String) it6.next();
                int iIntValue = (!map2.containsKey(str41) || (num = (Integer) map2.get(str41)) == null) ? 0 : num.intValue();
                Iterator it7 = it6;
                zm20 zm20Var = (zm20) this.y.get(str41);
                if (zm20Var != null) {
                    zm20Var.d(iIntValue);
                }
                it6 = it7;
            }
        }
        if (hashSet.isEmpty()) {
            str7 = "CUSTOM,";
        } else {
            if (this.x == null) {
                this.x = new HashMap();
            }
            Iterator it8 = hashSet.iterator();
            while (it8.hasNext()) {
                String str42 = (String) it8.next();
                if (!this.x.containsKey(str42)) {
                    if (str42.startsWith(str35)) {
                        SparseArray sparseArray2 = new SparseArray();
                        it = it8;
                        String str43 = str42.split(",")[1];
                        for (vgh vghVar4 : arrayList4) {
                            String str44 = str35;
                            HashMap map4 = map2;
                            HashMap map5 = vghVar4.e;
                            if (map5 != null && (l76Var2 = (l76) map5.get(str43)) != null) {
                                sparseArray2.append(vghVar4.a, l76Var2);
                            }
                            map2 = map4;
                            str35 = str44;
                        }
                        map = map2;
                        str10 = str35;
                        jn20 jn20Var2 = new jn20();
                        jn20Var2.m = new SparseArray();
                        jn20Var2.k = str42.split(",")[1];
                        jn20Var2.l = sparseArray2;
                        jn20Var = jn20Var2;
                        obj4 = obj11;
                        obj5 = obj;
                    } else {
                        map = map2;
                        it = it8;
                        str10 = str35;
                        switch (str42.hashCode()) {
                            case -1249320806:
                                obj4 = obj11;
                                obj5 = obj;
                                b = str42.equals(obj4) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                obj5 = obj;
                                if (str42.equals(obj5)) {
                                    obj4 = obj11;
                                    b = 1;
                                } else {
                                    obj4 = obj11;
                                }
                                break;
                            case -1225497657:
                                if (str42.equals(obj2)) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 2;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case -1225497656:
                                if (str42.equals(str)) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 3;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case -1225497655:
                                if (str42.equals("translationZ")) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 4;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case -1001078227:
                                if (str42.equals(obj3)) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 5;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case -908189618:
                                if (str42.equals(str6)) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 6;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case -908189617:
                                if (str42.equals(str2)) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 7;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case -40300674:
                                if (str42.equals(str3)) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 8;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case -4379043:
                                if (str42.equals(str4)) {
                                    obj4 = obj11;
                                    obj5 = obj;
                                    b = 9;
                                } else {
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                break;
                            case 37232917:
                                if (str42.equals(str5)) {
                                    b2 = 10;
                                    b = b2;
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                obj4 = obj11;
                                obj5 = obj;
                                break;
                            case 92909918:
                                if (str42.equals("alpha")) {
                                    b2 = 11;
                                    b = b2;
                                    obj4 = obj11;
                                    obj5 = obj;
                                }
                                obj4 = obj11;
                                obj5 = obj;
                                break;
                            default:
                                obj4 = obj11;
                                obj5 = obj;
                                break;
                        }
                        switch (b) {
                            case 0:
                                in20Var = new in20((byte) 3);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 1:
                                in20Var = new in20((byte) 4);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 2:
                                in20Var = new in20((byte) 7);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 3:
                                in20Var = new in20((byte) 8);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 4:
                                in20Var = new in20((byte) 9);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 5:
                                ln20 ln20Var = new ln20();
                                ln20Var.k = false;
                                in20Var = ln20Var;
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 6:
                                in20Var = new in20((byte) 5);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 7:
                                in20Var = new in20((byte) 6);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 8:
                                in20Var = new in20((byte) 2);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 9:
                                in20Var = new in20((byte) 1);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 10:
                                in20Var = new kn20();
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            case 11:
                                in20Var = new in20((byte) 0);
                                str5 = str5;
                                obj2 = obj2;
                                in20Var.i = j;
                                mn20Var = in20Var;
                                break;
                            default:
                                jn20Var = null;
                                break;
                        }
                        if (mn20Var != null) {
                            mn20Var.f = str42;
                            this.x.put(str42, mn20Var);
                        }
                        obj = obj5;
                        obj11 = obj4;
                        obj2 = obj2;
                        it8 = it;
                        map2 = map;
                        str35 = str10;
                        str5 = str5;
                    }
                    mn20Var = jn20Var;
                    if (mn20Var != null) {
                        mn20Var.f = str42;
                        this.x.put(str42, mn20Var);
                    }
                    obj = obj5;
                    obj11 = obj4;
                    obj2 = obj2;
                    it8 = it;
                    map2 = map;
                    str35 = str10;
                    str5 = str5;
                }
            }
            HashMap map6 = map2;
            str7 = str35;
            for (vgh vghVar5 : arrayList4) {
                if (vghVar5 instanceof xhh) {
                    ((xhh) vghVar5).g(this.x);
                }
            }
            for (String str45 : this.x.keySet()) {
                HashMap map7 = map6;
                ((mn20) this.x.get(str45)).e(map7.containsKey(str45) ? ((Integer) map7.get(str45)).intValue() : 0);
                map6 = map7;
            }
        }
        int size = arrayList2.size();
        int i12 = size + 2;
        lbl[] lblVarArr = new lbl[i12];
        lblVarArr[0] = lblVar3;
        lblVarArr[size + 1] = lblVar2;
        if (arrayList2.size() > 0 && this.e == -1) {
            this.e = 0;
        }
        Iterator it9 = arrayList2.iterator();
        int i13 = 1;
        while (it9.hasNext()) {
            lblVarArr[i13] = (lbl) it9.next();
            i13++;
        }
        HashSet hashSet12 = new HashSet();
        for (String str46 : lblVar2.o.keySet()) {
            lbl lblVar8 = lblVar3;
            if (lblVar8.o.containsKey(str46)) {
                str9 = str7;
                hashSet4 = hashSet2;
                if (!hashSet4.contains(str9 + str46)) {
                    hashSet12.add(str46);
                }
            } else {
                hashSet4 = hashSet2;
                str9 = str7;
            }
            lblVar3 = lblVar8;
            str7 = str9;
            hashSet2 = hashSet4;
        }
        String[] strArr = (String[]) hashSet12.toArray(new String[0]);
        this.r = strArr;
        this.s = new int[strArr.length];
        int i14 = 0;
        while (true) {
            String[] strArr2 = this.r;
            if (i14 < strArr2.length) {
                String str47 = strArr2[i14];
                this.s[i14] = 0;
                for (int i15 = 0; i15 < i12; i15++) {
                    if (lblVarArr[i15].o.containsKey(str47) && (l76Var = (l76) lblVarArr[i15].o.get(str47)) != null) {
                        int[] iArr = this.s;
                        iArr[i14] = l76Var.d() + iArr[i14];
                        break;
                    }
                }
                i14++;
            } else {
                boolean z = lblVarArr[0].k != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                for (int i16 = 1; i16 < i12; i16++) {
                    lbl lblVar9 = lblVarArr[i16];
                    lbl lblVar10 = lblVarArr[i16 - 1];
                    boolean zB = lbl.b(lblVar9.f, lblVar10.f);
                    boolean zB2 = lbl.b(lblVar9.g, lblVar10.g);
                    zArr[0] = zArr[0] | lbl.b(lblVar9.e, lblVar10.e);
                    boolean z2 = zB | zB2 | z;
                    zArr[1] = zArr[1] | z2;
                    zArr[2] = z2 | zArr[2];
                    zArr[3] = zArr[3] | lbl.b(lblVar9.h, lblVar10.h);
                    zArr[4] = lbl.b(lblVar9.i, lblVar10.i) | zArr[4];
                }
                int i17 = 0;
                for (int i18 = 1; i18 < length; i18++) {
                    if (zArr[i18]) {
                        i17++;
                    }
                }
                this.o = new int[i17];
                int iMax = Math.max(2, i17);
                this.p = new double[iMax];
                this.q = new double[iMax];
                int i19 = 0;
                for (int i20 = 1; i20 < length; i20++) {
                    if (zArr[i20]) {
                        this.o[i19] = i20;
                        i19++;
                    }
                }
                int[] iArr2 = {i12, this.o.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i12];
                int i21 = 0;
                while (i21 < i12) {
                    lbl lblVar11 = lblVarArr[i21];
                    double[] dArr3 = dArr[i21];
                    int[] iArr3 = this.o;
                    lbl[] lblVarArr2 = lblVarArr;
                    int i22 = 6;
                    float[] fArr = {lblVar11.e, lblVar11.f, lblVar11.g, lblVar11.h, lblVar11.i, lblVar11.j};
                    int i23 = 0;
                    int i24 = 0;
                    while (i23 < iArr3.length) {
                        int i25 = iArr3[i23];
                        if (i25 < i22) {
                            dArr3[i24] = fArr[i25];
                            i24++;
                        }
                        i23++;
                        i22 = 6;
                    }
                    dArr2[i21] = lblVarArr2[i21].d;
                    i21++;
                    lblVarArr = lblVarArr2;
                }
                lbl[] lblVarArr3 = lblVarArr;
                int i26 = 0;
                while (true) {
                    int[] iArr4 = this.o;
                    if (i26 < iArr4.length) {
                        if (iArr4[i26] < 6) {
                            String strP = u.p(new StringBuilder(), lbl.s[this.o[i26]], " [");
                            for (int i27 = 0; i27 < i12; i27++) {
                                strP = strP + dArr[i27][i26];
                            }
                        }
                        i26++;
                    } else {
                        this.j = new k4q[this.r.length + 1];
                        int i28 = 0;
                        while (true) {
                            String[] strArr3 = this.r;
                            if (i28 >= strArr3.length) {
                                this.j[0] = k4q.K(this.e, dArr2, dArr);
                                if (lblVarArr3[0].k != -1) {
                                    int[] iArr5 = new int[i12];
                                    double[] dArr4 = new double[i12];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i12, 2);
                                    for (int i29 = 0; i29 < i12; i29++) {
                                        lbl lblVar12 = lblVarArr3[i29];
                                        iArr5[i29] = lblVar12.k;
                                        dArr4[i29] = lblVar12.d;
                                        double[] dArr6 = dArr5[i29];
                                        dArr6[0] = lblVar12.f;
                                        dArr6[1] = lblVar12.g;
                                    }
                                    this.k = new jz1(iArr5, dArr4, dArr5);
                                }
                                this.z = new HashMap();
                                float fC = Float.NaN;
                                for (String str48 : hashSet3) {
                                    yl20 yl20VarB = yl20.b(str48);
                                    if (yl20VarB != null) {
                                        if (yl20VarB.e == 1 && Float.isNaN(fC)) {
                                            fC = c();
                                        }
                                        yl20VarB.b = str48;
                                        this.z.put(str48, yl20VarB);
                                    }
                                }
                                for (vgh vghVar6 : arrayList4) {
                                    if (vghVar6 instanceof ghh) {
                                        ((ghh) vghVar6).g(this.z);
                                    }
                                }
                                Iterator it10 = this.z.values().iterator();
                                while (it10.hasNext()) {
                                    ((yl20) it10.next()).e();
                                }
                                return;
                            }
                            String str49 = strArr3[i28];
                            int i30 = 0;
                            int i31 = 0;
                            double[] dArr7 = null;
                            double[][] dArr8 = null;
                            while (i30 < i12) {
                                if (lblVarArr3[i30].o.containsKey(str49)) {
                                    if (dArr8 == null) {
                                        dArr7 = new double[i12];
                                        l76 l76Var4 = (l76) lblVarArr3[i30].o.get(str49);
                                        dArr8 = (double[][]) Array.newInstance((Class<?>) cls, i12, l76Var4 == null ? 0 : l76Var4.d());
                                    }
                                    lbl lblVar13 = lblVarArr3[i30];
                                    dArr7[i31] = lblVar13.d;
                                    double[] dArr9 = dArr8[i31];
                                    l76 l76Var5 = (l76) lblVar13.o.get(str49);
                                    if (l76Var5 != null) {
                                        if (l76Var5.d() == 1) {
                                            dArr9[0] = l76Var5.b();
                                        } else {
                                            int iD = l76Var5.d();
                                            float[] fArr2 = new float[iD];
                                            l76Var5.c(fArr2);
                                            int i32 = 0;
                                            int i33 = 0;
                                            while (i32 < iD) {
                                                dArr9[i33] = fArr2[i32];
                                                i32++;
                                                str49 = str49;
                                                i33++;
                                                i28 = i28;
                                                i30 = i30;
                                            }
                                        }
                                    }
                                    i3 = i28;
                                    str8 = str49;
                                    i4 = i30;
                                    i31++;
                                } else {
                                    i3 = i28;
                                    str8 = str49;
                                    i4 = i30;
                                }
                                i30 = i4 + 1;
                                str49 = str8;
                                i28 = i3;
                            }
                            int i34 = i28;
                            double[] dArrCopyOf = Arrays.copyOf(dArr7, i31);
                            double[][] dArr10 = (double[][]) Arrays.copyOf(dArr8, i31);
                            int i35 = i34 + 1;
                            this.j[i35] = k4q.K(this.e, dArrCopyOf, dArr10);
                            i28 = i35;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        lbl lblVar = this.f;
        sb.append(lblVar.f);
        sb.append(" y: ");
        sb.append(lblVar.g);
        sb.append(" end: x: ");
        lbl lblVar2 = this.g;
        sb.append(lblVar2.f);
        sb.append(" y: ");
        sb.append(lblVar2.g);
        return sb.toString();
    }
}
