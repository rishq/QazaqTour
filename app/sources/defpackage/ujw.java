package defpackage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Size;
import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e;
import ch.qos.logback.classic.Level;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ujw {
    public static final p g = new p((byte) 24);
    public static final p h = new p((byte) 25);
    public static final yj30 i = new yj30(24);
    public static final yj30 j = new yj30(25);
    public final Object a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;

    public ujw(byte b) {
        switch (b) {
            case 1:
                this.f = new q670[5];
                this.a = new ArrayList();
                this.b = -1;
                break;
            case 2:
            default:
                this.f = new tjw[5];
                this.a = new ArrayList();
                this.b = -1;
                break;
            case 3:
                int[] iArr = new int[2];
                this.a = iArr;
                int[] iArr2 = new int[1];
                this.f = iArr2;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(80);
                byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
                floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f});
                floatBufferAsFloatBuffer.position(0);
                ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(24);
                byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
                IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect2.asIntBuffer();
                intBufferAsIntBuffer.put(new int[]{2, 1, 0, 0, 3, 2});
                intBufferAsIntBuffer.position(0);
                int iGlCreateShader = GLES20.glCreateShader(35633);
                GLES20.glShaderSource(iGlCreateShader, "precision highp float;\nattribute vec3 vertexPosition;\nattribute vec2 uvs;\nvarying vec2 varUvs;\nuniform mat4 mvp;\n\nvoid main()\n{\n\tvarUvs = uvs;\n\tgl_Position = mvp * vec4(vertexPosition, 1.0);\n}");
                GLES20.glCompileShader(iGlCreateShader);
                int iGlCreateShader2 = GLES20.glCreateShader(35632);
                GLES20.glShaderSource(iGlCreateShader2, "precision mediump float;\n\nvarying vec2 varUvs;\nuniform sampler2D texSampler;\n\nvoid main()\n{\t\n\tgl_FragColor = texture2D(texSampler, varUvs);\n}");
                GLES20.glCompileShader(iGlCreateShader2);
                int iGlCreateProgram = GLES20.glCreateProgram();
                GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
                GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
                GLES20.glLinkProgram(iGlCreateProgram);
                this.c = GLES20.glGetAttribLocation(iGlCreateProgram, "vertexPosition");
                this.d = GLES20.glGetAttribLocation(iGlCreateProgram, "uvs");
                this.e = GLES20.glGetUniformLocation(iGlCreateProgram, "mvp");
                GLES20.glGetUniformLocation(iGlCreateProgram, "texSampler");
                this.b = iGlCreateProgram;
                GLES20.glGenBuffers(2, iArr, 0);
                GLES20.glBindBuffer(34962, iArr[0]);
                GLES20.glBufferData(34962, 80, floatBufferAsFloatBuffer, 35048);
                GLES20.glBindBuffer(34963, iArr[1]);
                GLES20.glBufferData(34963, 24, intBufferAsIntBuffer, 35048);
                GLES20.glGenTextures(1, iArr2, 0);
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
                break;
        }
    }

    public void a(int i2, float f) {
        tjw tjwVar;
        tjw[] tjwVarArr = (tjw[]) this.f;
        ArrayList arrayList = (ArrayList) this.a;
        if (this.b != 1) {
            Collections.sort(arrayList, g);
            this.b = 1;
        }
        int i3 = this.e;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.e = i4;
            tjwVar = tjwVarArr[i4];
        } else {
            tjwVar = new tjw();
        }
        int i5 = this.c;
        this.c = i5 + 1;
        tjwVar.a = i5;
        tjwVar.b = i2;
        tjwVar.c = f;
        arrayList.add(tjwVar);
        this.d += i2;
        while (true) {
            int i6 = this.d;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            tjw tjwVar2 = (tjw) arrayList.get(0);
            int i8 = tjwVar2.b;
            if (i8 <= i7) {
                this.d -= i8;
                arrayList.remove(0);
                int i9 = this.e;
                if (i9 < 5) {
                    this.e = i9 + 1;
                    tjwVarArr[i9] = tjwVar2;
                }
            } else {
                tjwVar2.b = i8 - i7;
                this.d -= i7;
            }
        }
    }

    public void b() {
        View view = (View) u.f(1, (ArrayList) this.a);
        f0x f0xVar = (f0x) view.getLayoutParams();
        this.c = ((StaggeredGridLayoutManager) this.f).s.b(view);
        f0xVar.getClass();
    }

    public void c() {
        ((ArrayList) this.a).clear();
        this.b = Level.ALL_INT;
        this.c = Level.ALL_INT;
        this.d = 0;
    }

    public void d(Size size, Bitmap bitmap, float[] fArr) {
        int height;
        int width;
        int[] iArr = (int[]) this.a;
        size.getClass();
        bitmap.getClass();
        GLES20.glClear(16640);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        if (size.getHeight() == size.getWidth()) {
            width = (size.getWidth() - bitmap.getWidth()) / 2;
            height = (size.getHeight() - bitmap.getHeight()) / 2;
        } else {
            height = 0;
            width = 0;
        }
        GLES20.glViewport(width, height, bitmap.getWidth(), bitmap.getHeight());
        GLES20.glUseProgram(this.b);
        GLES20.glUniformMatrix4fv(this.e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, ((int[]) this.f)[0]);
        GLES20.glPixelStorei(3317, 1);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glBindBuffer(34962, iArr[0]);
        GLES20.glBindBuffer(34963, iArr[1]);
        GLES20.glEnableVertexAttribArray(this.c);
        GLES20.glVertexAttribPointer(this.c, 3, 5126, false, 20, 0);
        GLES20.glEnableVertexAttribArray(this.d);
        GLES20.glVertexAttribPointer(this.d, 2, 5126, false, 20, 12);
        GLES20.glDrawElements(4, 6, 5125, 0);
    }

    public int e() {
        boolean z = ((StaggeredGridLayoutManager) this.f).x;
        ArrayList arrayList = (ArrayList) this.a;
        return z ? g(arrayList.size() - 1, -1) : g(0, arrayList.size());
    }

    public int f() {
        boolean z = ((StaggeredGridLayoutManager) this.f).x;
        ArrayList arrayList = (ArrayList) this.a;
        return z ? g(0, arrayList.size()) : g(arrayList.size() - 1, -1);
    }

    public int g(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f;
        int iJ = staggeredGridLayoutManager.s.j();
        int iG = staggeredGridLayoutManager.s.g();
        int i4 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View view = (View) ((ArrayList) this.a).get(i2);
            int iE = staggeredGridLayoutManager.s.e(view);
            int iB = staggeredGridLayoutManager.s.b(view);
            boolean z = iE <= iG;
            boolean z2 = iB >= iJ;
            if (z && z2 && (iE < iJ || iB > iG)) {
                return e.O(view);
            }
            i2 += i4;
        }
        return -1;
    }

    public int h(int i2) {
        int i3 = this.c;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (((ArrayList) this.a).size() == 0) {
            return i2;
        }
        b();
        return this.c;
    }

    public View i(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f;
        ArrayList arrayList = (ArrayList) this.a;
        View view = null;
        if (i3 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.x && e.O(view2) >= i2) || ((!staggeredGridLayoutManager.x && e.O(view2) <= i2) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            View view3 = (View) arrayList.get(i4);
            if ((staggeredGridLayoutManager.x && e.O(view3) <= i2) || ((!staggeredGridLayoutManager.x && e.O(view3) >= i2) || !view3.hasFocusable())) {
                break;
            }
            i4++;
            view = view3;
        }
        return view;
    }

    public float j() {
        ArrayList arrayList = (ArrayList) this.a;
        if (this.b != 0) {
            Collections.sort(arrayList, h);
            this.b = 0;
        }
        float f = 0.5f * this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            tjw tjwVar = (tjw) arrayList.get(i3);
            i2 += tjwVar.b;
            if (i2 >= f) {
                return tjwVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((tjw) u.f(1, arrayList)).c;
    }

    public int k(int i2) {
        ArrayList arrayList = (ArrayList) this.a;
        int i3 = this.b;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (arrayList.size() == 0) {
            return i2;
        }
        View view = (View) arrayList.get(0);
        f0x f0xVar = (f0x) view.getLayoutParams();
        this.b = ((StaggeredGridLayoutManager) this.f).s.e(view);
        f0xVar.getClass();
        return this.b;
    }

    public float l() {
        ArrayList arrayList = (ArrayList) this.a;
        if (this.b != 0) {
            Collections.sort(arrayList, j);
            this.b = 0;
        }
        float f = this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            float f2 = 0.5f * f;
            q670 q670Var = (q670) arrayList.get(i3);
            i2 += q670Var.b;
            if (i2 >= f2) {
                return q670Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((q670) arrayList.get(arrayList.size() - 1)).c;
    }

    public void m(int i2, float f) {
        q670 q670Var;
        q670[] q670VarArr = (q670[]) this.f;
        ArrayList arrayList = (ArrayList) this.a;
        if (this.b != 1) {
            Collections.sort(arrayList, i);
            this.b = 1;
        }
        int i3 = this.e;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.e = i4;
            q670Var = q670VarArr[i4];
        } else {
            q670Var = new q670();
        }
        int i5 = this.c;
        this.c = i5 + 1;
        q670Var.a = i5;
        q670Var.b = i2;
        q670Var.c = f;
        arrayList.add(q670Var);
        this.d += i2;
        while (true) {
            int i6 = this.d;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            q670 q670Var2 = (q670) arrayList.get(0);
            int i8 = q670Var2.b;
            if (i8 <= i7) {
                this.d -= i8;
                arrayList.remove(0);
                int i9 = this.e;
                if (i9 < 5) {
                    this.e = i9 + 1;
                    q670VarArr[i9] = q670Var2;
                }
            } else {
                q670Var2.b = i8 - i7;
                this.d -= i7;
            }
        }
    }

    public ujw(StaggeredGridLayoutManager staggeredGridLayoutManager, int i2) {
        this.f = staggeredGridLayoutManager;
        this.a = new ArrayList();
        this.b = Level.ALL_INT;
        this.c = Level.ALL_INT;
        this.d = 0;
        this.e = i2;
    }
}
