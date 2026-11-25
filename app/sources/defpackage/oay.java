package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oay implements uud {
    public final mpd c;
    public skd d;
    public y7t e;
    public final ArrayList f;
    public final ArrayDeque b = new ArrayDeque();
    public boolean g = false;

    public oay(mpd mpdVar) {
        egj.R();
        this.c = mpdVar;
        this.f = new ArrayList();
    }

    @Override // defpackage.uud
    public final void a(vud vudVar) {
        ((dif) doj.D()).execute(new nay(this, (byte) 1));
    }

    public final void b() {
        byte b;
        egj.R();
        ImageCaptureException imageCaptureException = new ImageCaptureException("Camera is closed.", null);
        ArrayDeque arrayDeque = this.b;
        Iterator it = arrayDeque.iterator();
        while (true) {
            b = 7;
            if (!it.hasNext()) {
                break;
            }
            nv2 nv2Var = (nv2) it.next();
            nv2Var.c.execute(new w0v(nv2Var, imageCaptureException, b));
        }
        arrayDeque.clear();
        for (y7t y7tVar : new ArrayList(this.f)) {
            y7tVar.getClass();
            egj.R();
            if (!y7tVar.d.c.isDone()) {
                egj.R();
                y7tVar.g = true;
                ed4 ed4Var = y7tVar.i;
                Objects.requireNonNull(ed4Var);
                ed4Var.cancel(true);
                y7tVar.e.b(imageCaptureException);
                y7tVar.f.a(null);
                egj.R();
                nv2 nv2Var2 = y7tVar.a;
                nv2Var2.c.execute(new w0v(nv2Var2, imageCaptureException, b));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        ww3 ww3Var;
        p14 p14Var;
        ffg ffgVar;
        egj.R();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (this.e != null) {
            Log.d("TakePictureManagerImpl", "There is already a request in-flight.");
            return;
        }
        if (this.g) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        skd skdVar = this.d;
        skdVar.getClass();
        egj.R();
        if (((sb60) skdVar.d).n() == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        nv2 nv2Var = (nv2) this.b.poll();
        if (nv2Var == null) {
            Log.d("TakePictureManagerImpl", "No new request.");
            return;
        }
        y7t y7tVar = new y7t(nv2Var, this);
        byte b = 0;
        boolean z = true;
        oo3.D(null, !(this.e != null));
        this.e = y7tVar;
        egj.R();
        y7tVar.c.c.k(new nay(this, b), pg9.b());
        this.f.add(y7tVar);
        egj.R();
        y7tVar.d.c.k(new w0v(this, y7tVar, (byte) 6), pg9.b());
        skd skdVar2 = this.d;
        egj.R();
        ww3 ww3Var2 = y7tVar.c;
        skdVar2.getClass();
        egj.R();
        w74 w74Var = (w74) ((ebg) skdVar2.b).b(ebg.e, new w74(Arrays.asList(new p84())));
        Objects.requireNonNull(w74Var);
        int i = skd.f;
        skd.f = i + 1;
        br2 br2Var = (br2) skdVar2.e;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(w74Var.hashCode());
        List<p84> list = w74Var.a;
        Objects.requireNonNull(list);
        for (p84 p84Var : list) {
            vz3 vz3Var = new vz3();
            y74 y74Var = (y74) skdVar2.c;
            byte b2 = b;
            vz3Var.a = y74Var.c;
            vz3Var.c(y74Var.b);
            vz3Var.a(nv2Var.k);
            ffg ffgVar2 = br2Var.c;
            int i2 = br2Var.g;
            ArrayList arrayList2 = br2Var.h;
            Objects.requireNonNull(ffgVar2);
            vz3Var.d(ffgVar2);
            skd skdVar3 = skdVar2;
            if (arrayList2.size() > 1 && (ffgVar = br2Var.d) != null) {
                vz3Var.d(ffgVar);
            }
            ffg ffgVar3 = br2Var.e;
            boolean z2 = ffgVar3 != null ? 1 : b2;
            if (z2 != 0) {
                Objects.requireNonNull(ffgVar3);
                vz3Var.d(ffgVar3);
            }
            vz3Var.b = z2;
            if (khg.u0(i2) || i2 == 32) {
                if (((ImageCaptureRotationOptionQuirk) jb9.a.d(ImageCaptureRotationOptionQuirk.class)) != null) {
                    er2 er2Var = y74.i;
                } else {
                    ((zgl) vz3Var.e).n(y74.i, Integer.valueOf(nv2Var.g));
                }
                er2 er2Var2 = y74.j;
                Rect rect = nv2Var.e;
                Size size = br2Var.f;
                RectF rectF = io00.a;
                if (rect.left == 0 && rect.top == 0) {
                    ww3Var = ww3Var2;
                    if (rect.width() == size.getWidth()) {
                        rect.height();
                        size.getHeight();
                    }
                } else {
                    ww3Var = ww3Var2;
                }
                ((zgl) vz3Var.e).n(er2Var2, Integer.valueOf(nv2Var.h));
            } else {
                ww3Var = ww3Var2;
            }
            vz3Var.c(p84Var.a.b);
            ((yhl) vz3Var.g).a.put(strValueOf, Integer.valueOf(b2));
            ((yhl) vz3Var.g).a.put("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i));
            vz3Var.b(br2Var.a);
            if (arrayList2.size() > 1 && (p14Var = br2Var.b) != null) {
                vz3Var.b(p14Var);
            }
            arrayList.add(vz3Var.e());
            z = true;
            b = b2;
            skdVar2 = skdVar3;
            w74Var = w74Var;
            ww3Var2 = ww3Var;
        }
        boolean z3 = b;
        boolean z4 = z;
        tb60 tb60Var = new tb60(arrayList, y7tVar, z3, (byte) 12);
        ubr ubrVar = new ubr(w74Var, nv2Var, y7tVar, ww3Var2, i);
        skd skdVar4 = this.d;
        skdVar4.getClass();
        egj.R();
        ((br2) skdVar4.e).j.accept(ubrVar);
        egj.R();
        dbg dbgVar = (dbg) this.c.c;
        synchronized (dbgVar.r) {
            try {
                if (dbgVar.r.get() == null) {
                    dbgVar.r.set(Integer.valueOf(dbgVar.E()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dbg dbgVar2 = (dbg) this.c.c;
        egj.R();
        ed4 ed4VarC0 = k4q.c0(dbgVar2.d().g(arrayList, dbgVar2.q, dbgVar2.s), new ox50((Object) new s4f((byte) 27), (byte) 26), pg9.b());
        ed4VarC0.k(new b6e(ed4VarC0, new unm(this, tb60Var), (byte) 0), doj.D());
        egj.R();
        if (y7tVar.i != null) {
            z4 = false;
        }
        oo3.D("CaptureRequestFuture can only be set once.", z4);
        y7tVar.i = ed4VarC0;
    }

    public final void d(nv2 nv2Var) {
        egj.R();
        chj.D("TakePictureManagerImpl", "Add a new request for retrying.");
        this.b.addFirst(nv2Var);
        c();
    }
}
