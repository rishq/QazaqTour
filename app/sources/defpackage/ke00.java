package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ke00 {
    public static final String a;

    static {
        String taskName = i1y.TRAIL_PHOTO.getTaskName();
        taskName.getClass();
        a = "NoFile-".concat(taskName);
    }

    public static final void a(lvw lvwVar, Exception exc) {
        tfj.k(lvwVar.d, a, "Error deleting user photos", exc, null, null, 24);
    }

    public static final void b(lvw lvwVar, int i) {
        tfj.i(lvwVar.d, a, d6e.h(i, "performDelete for ", " items"), null, 12);
    }

    public static final void c(lvw lvwVar, int i) {
        lvwVar.getClass();
        lvwVar.g(Integer.valueOf(i), "trail_photo_photos_to_sync");
        kvw kvwVar = lvwVar.d;
        String str = a;
        if (i == 0) {
            tfj.i(kvwVar, str, "processAllPhotos no photos to process", null, 12);
        } else {
            tfj.i(kvwVar, str, d6e.h(i, "processing ", " photos"), null, 12);
        }
    }

    public static final void d(lvw lvwVar, Throwable th) {
        th.getClass();
        tfj.k(lvwVar.d, a, "Unable to retrieve photo items", th, null, null, 24);
    }

    public static final void e(lvw lvwVar, int i) {
        tfj.i(lvwVar.d, a, d6e.h(i, "Doing Retrieve for ", " items"), null, 12);
    }

    public static final void f(lvw lvwVar, tc00 tc00Var) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("processAllPhotos", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("processAllPhotos", ofyVar.o(), eazVar, ruwVar);
        try {
            tc00Var.invoke(lvwVar2);
            phd.k("processAllPhotos", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("processAllPhotos", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }
}
