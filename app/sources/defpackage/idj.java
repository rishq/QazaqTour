package defpackage;

import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class idj extends lwx implements Function2 {
    public lvw h;
    public String i;
    public sb60 j;
    public lvw k;
    public lvw l;
    public File m;
    public File n;
    public lvw o;
    public String p;
    public lvw q;
    public byte r;
    public final /* synthetic */ lvw s;
    public final /* synthetic */ File t;
    public final /* synthetic */ sb60 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idj(lvw lvwVar, File file, sb60 sb60Var, Continuation continuation) {
        super(2, continuation);
        this.s = lvwVar;
        this.t = file;
        this.u = sb60Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new idj(this.s, this.t, this.u, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((idj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x032f A[Catch: all -> 0x032b, TRY_ENTER, TryCatch #6 {all -> 0x032b, blocks: (B:48:0x0142, B:112:0x032f, B:113:0x0336), top: B:150:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x036a A[Catch: all -> 0x037e, TryCatch #20 {all -> 0x037e, blocks: (B:124:0x0364, B:126:0x036a, B:129:0x0383, B:133:0x0389), top: B:175:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0387  */
    /* JADX WARN: Code duplicated, block: B:132:0x0388  */
    /* JADX WARN: Code duplicated, block: B:48:0x0142 A[Catch: all -> 0x032b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x032b, blocks: (B:48:0x0142, B:112:0x032f, B:113:0x0336), top: B:150:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ad A[Catch: all -> 0x02f7, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x02f7, blocks: (B:55:0x01ad, B:99:0x02fe, B:100:0x0305), top: B:166:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0210  */
    /* JADX WARN: Code duplicated, block: B:62:0x0218 A[Catch: all -> 0x02c5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02c5, blocks: (B:62:0x0218, B:85:0x02c8, B:86:0x02cf), top: B:143:0x0216 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0271  */
    /* JADX WARN: Code duplicated, block: B:70:0x027a A[Catch: all -> 0x0293, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0293, blocks: (B:70:0x027a, B:78:0x02a8, B:79:0x02bd), top: B:157:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x029a A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #4 {all -> 0x002a, blocks: (B:9:0x0023, B:68:0x0276, B:74:0x029a, B:75:0x02a1), top: B:146:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x02c8 A[Catch: all -> 0x02c5, TRY_ENTER, TryCatch #2 {all -> 0x02c5, blocks: (B:62:0x0218, B:85:0x02c8, B:86:0x02cf), top: B:143:0x0216 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02fe A[Catch: all -> 0x02f7, TRY_ENTER, TryCatch #15 {all -> 0x02f7, blocks: (B:55:0x01ad, B:99:0x02fe, B:100:0x0305), top: B:166:0x01ab }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0297: MOVE (r15 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:664), block:B:73:0x0294 */
    /* JADX WARN: Type inference failed for: r10v14, types: [lvw] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [lvw] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [sb60] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [lvw] */
    /* JADX WARN: Type inference failed for: r11v16, types: [sb60] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [lvw] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [lvw] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [sb60] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [lvw] */
    /* JADX WARN: Type inference failed for: r12v21, types: [sb60] */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16, types: [sb60] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v3, types: [sb60] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [sb60] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36, types: [lvw] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39, types: [lvw] */
    /* JADX WARN: Type inference failed for: r3v46, types: [lvw] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [lvw] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [lvw] */
    /* JADX WARN: Type inference failed for: r5v2, types: [sb60] */
    /* JADX WARN: Type inference failed for: r5v20, types: [lvw] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v28, types: [lvw] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [lvw] */
    /* JADX WARN: Type inference failed for: r6v13, types: [lvw] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v21, types: [lvw] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [lvw] */
    /* JADX WARN: Type inference failed for: r8v11, types: [lvw] */
    /* JADX WARN: Type inference failed for: r8v21, types: [lvw] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [lvw] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [lvw] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2, types: [lvw] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v5, types: [lvw] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [lvw] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? lvwVar;
        ?? r13;
        ?? r14;
        lvw lvwVar2;
        lvw lvwVar3;
        Object fctVar;
        ?? r4;
        ?? r5;
        ?? r6;
        lvw lvwVar4;
        Throwable thB;
        File file;
        lvw lvwVar5;
        String str;
        lvw lvwVar6;
        ?? r8;
        ?? r12;
        Object objK0;
        File file2;
        ?? r11;
        ?? r9;
        String str2;
        lvw lvwVar7;
        ?? r7;
        ?? r15;
        ?? r16;
        lvw lvwVar8;
        Object objK1;
        File file3;
        lvw lvwVar9;
        ?? r17;
        ?? r18;
        ?? r10;
        String str3;
        lvw lvwVar10;
        ?? r19;
        ?? r110;
        ?? r111;
        ?? r112;
        Object objK2;
        File file4;
        ?? r20;
        ?? r113;
        ?? r21;
        String str4;
        lvw lvwVar11;
        lvw lvwVar12;
        ?? r3;
        Object objZ;
        ?? r22;
        ?? r23;
        ?? r24;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.r;
        Object obj2 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        try {
            if (b == 0) {
                hzg.W(obj);
                lvwVar3 = this.s;
                ofy ofyVar = lvwVar3.a;
                File file5 = this.t;
                r13 = this.u;
                eaz eazVar = lvwVar3.b;
                r14 = "logExport_archive";
                ruw ruwVar = new ruw("logExport_archive", lvwVar3.c);
                lvwVar = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("logExport_archive", ofyVar.o(), eazVar, ruwVar);
                try {
                    ect ectVar = gct.c;
                    File file6 = new File(file5, "logExport");
                    file = new File(file5, "logExport.atzip");
                    if (file.exists()) {
                        file.delete();
                    }
                    if (file6.exists()) {
                        File[] fileArrListFiles = file6.listFiles();
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                        for (File file7 : fileArrListFiles) {
                            file7.getClass();
                            byc.h(file7);
                        }
                    }
                    ruw ruwVar2 = new ruw("logExport_writeManifest", lvwVar.c);
                    lvwVar5 = new lvw(ofyVar, eazVar, ruwVar2);
                    ofyVar.o().n(eazVar, ruwVar2, new hvw("logExport_writeManifest"));
                    try {
                        skd skdVar = (skd) r13.c;
                        this.h = lvwVar3;
                        this.i = "logExport_archive";
                        this.j = r13;
                        this.k = lvwVar;
                        this.l = lvwVar;
                        this.m = file6;
                        this.n = file;
                        this.o = lvwVar;
                        this.p = "logExport_writeManifest";
                        this.q = lvwVar5;
                        this.r = (byte) 1;
                        objK0 = ln1.K0((io6) skdVar.d, new a01((Object) file6, (Object) skdVar, (Continuation) (z ? 1 : 0), (byte) 22), this);
                        if (objK0 != vo6Var) {
                            str = "logExport_writeManifest";
                            ?? r25 = lvwVar;
                            file2 = file6;
                            r11 = r25;
                            r8 = r25;
                            r9 = lvwVar;
                            r13 = r13;
                            r14 = r14;
                            if (objK0 != null) {
                                throw new IllegalArgumentException("Failed to write manifest.json");
                            }
                            vfy vfyVarO = r8.a.o();
                            eaz eazVar2 = r8.b;
                            ruw ruwVar3 = lvwVar5.c;
                            str.getClass();
                            vfyVarO.y(eazVar2, ruwVar3, new hvw(str));
                            str2 = "logExport_writeSessionData";
                            ofy ofyVar2 = r9.a;
                            eaz eazVar3 = r9.b;
                            ruw ruwVar4 = new ruw("logExport_writeSessionData", r9.c);
                            lvwVar7 = new lvw(ofyVar2, eazVar3, ruwVar4);
                            r9.a.o().n(eazVar3, ruwVar4, new hvw("logExport_writeSessionData"));
                            zdk zdkVar = (zdk) r13.d;
                            this.h = lvwVar3;
                            this.i = r14;
                            this.j = r13;
                            this.k = r11;
                            this.l = r9;
                            this.m = file2;
                            this.n = file;
                            this.o = r9;
                            this.p = "logExport_writeSessionData";
                            this.q = lvwVar7;
                            this.r = (byte) 2;
                            objK1 = ln1.K0((io6) zdkVar.d, new wxo(file2, zdkVar, z2 ? 1 : 0, (byte) 10), this);
                            if (objK1 != vo6Var) {
                                r7 = r9;
                                file3 = file;
                                r15 = r13;
                                lvwVar9 = lvwVar3;
                                r10 = r9;
                                r11 = r11;
                                r18 = r14;
                                if (objK1 == null) {
                                    throw new IllegalArgumentException("Failed to write sessionData.json");
                                }
                                vfy vfyVarO2 = r7.a.o();
                                eaz eazVar4 = r7.b;
                                ruw ruwVar5 = lvwVar7.c;
                                str2.getClass();
                                vfyVarO2.y(eazVar4, ruwVar5, new hvw(str2));
                                str3 = "logExport_writeGpx";
                                ofy ofyVar3 = r10.a;
                                eaz eazVar5 = r10.b;
                                ruw ruwVar6 = new ruw("logExport_writeGpx", r10.c);
                                lvwVar10 = new lvw(ofyVar3, eazVar5, ruwVar6);
                                r10.a.o().n(eazVar5, ruwVar6, new hvw("logExport_writeGpx"));
                                xme xmeVar = (xme) r15.e;
                                this.h = lvwVar9;
                                this.i = r18;
                                this.j = r15;
                                this.k = r11;
                                this.l = r10;
                                this.m = file2;
                                this.n = file3;
                                this.o = r10;
                                this.p = "logExport_writeGpx";
                                this.q = lvwVar10;
                                this.r = (byte) 3;
                                objK2 = ln1.K0((io6) xmeVar.d, new wxo(file2, xmeVar, z3 ? 1 : 0, (byte) 6), this);
                                if (objK2 != vo6Var) {
                                    ?? r26 = r15;
                                    file4 = file2;
                                    r110 = r11;
                                    r111 = r26;
                                    r19 = r10;
                                    r20 = r18;
                                    r21 = r10;
                                    if (objK2 != null) {
                                        throw new IllegalArgumentException("Failed to write gpx recordings");
                                    }
                                    vfy vfyVarO3 = r19.a.o();
                                    eaz eazVar6 = r19.b;
                                    ruw ruwVar7 = lvwVar10.c;
                                    str3.getClass();
                                    vfyVarO3.y(eazVar6, ruwVar7, new hvw(str3));
                                    str4 = "logExport_writeAtzip";
                                    ofy ofyVar4 = r21.a;
                                    eaz eazVar7 = r21.b;
                                    ruw ruwVar8 = new ruw("logExport_writeAtzip", r21.c);
                                    lvwVar11 = new lvw(ofyVar4, eazVar7, ruwVar8);
                                    r21.a.o().n(eazVar7, ruwVar8, new hvw("logExport_writeAtzip"));
                                    mpd mpdVar = (mpd) r111.f;
                                    this.h = lvwVar9;
                                    this.i = r20;
                                    this.j = r111;
                                    this.k = r110;
                                    this.l = null;
                                    this.m = null;
                                    this.n = null;
                                    this.o = r21;
                                    this.p = "logExport_writeAtzip";
                                    this.q = lvwVar11;
                                    this.r = (byte) 4;
                                    objZ = mpdVar.z(lvwVar11, file3, file4, this);
                                    if (objZ != vo6Var) {
                                        lvwVar12 = lvwVar11;
                                        r3 = r21;
                                        r22 = r110;
                                        r23 = r111;
                                        lvwVar4 = lvwVar9;
                                        r24 = r20;
                                        fctVar = (File) objZ;
                                        if (fctVar == null) {
                                            throw new IllegalArgumentException("Failed to write atzip");
                                        }
                                        vfy vfyVarO4 = r3.a.o();
                                        eaz eazVar8 = r3.b;
                                        ruw ruwVar9 = lvwVar12.c;
                                        str4.getClass();
                                        vfyVarO4.y(eazVar8, ruwVar9, new hvw(str4));
                                        ect ectVar2 = gct.c;
                                        r4 = r22;
                                        r5 = r23;
                                        r6 = r24;
                                        thB = gct.b(fctVar);
                                        if (thB != null) {
                                            tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                                        }
                                        if (!(fctVar instanceof fct)) {
                                            obj2 = fctVar;
                                        }
                                        File file8 = (File) obj2;
                                        phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                                        return file8;
                                    }
                                }
                            }
                        }
                        return vo6Var;
                    } catch (Throwable th) {
                        th = th;
                        str = "logExport_writeManifest";
                        lvwVar6 = lvwVar5;
                        r8 = lvwVar;
                        r12 = r8;
                        vfy vfyVarO5 = r8.a.o();
                        eaz eazVar9 = r8.b;
                        ruw ruwVar10 = lvwVar6.c;
                        str.getClass();
                        vfyVarO5.y(eazVar9, ruwVar10, new hvw(str));
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                    r4 = lvwVar;
                    r5 = r13;
                    r6 = r14;
                    lvwVar4 = lvwVar3;
                    thB = gct.b(fctVar);
                    if (thB != null) {
                        tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                    }
                    if (!(fctVar instanceof fct)) {
                        obj2 = fctVar;
                    }
                    File file9 = (File) obj2;
                    phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                    return file9;
                }
            }
            if (b == 1) {
                lvwVar6 = this.q;
                str = this.p;
                r8 = this.o;
                File file10 = this.n;
                file2 = this.m;
                lvw lvwVar13 = this.l;
                r12 = this.k;
                r13 = this.j;
                r14 = this.i;
                lvwVar3 = this.h;
                try {
                    hzg.W(obj);
                    file = file10;
                    r9 = lvwVar13;
                    r11 = r12;
                    lvwVar5 = lvwVar6;
                    objK0 = obj;
                    r8 = r8;
                    r13 = r13;
                    r14 = r14;
                    try {
                        if (objK0 != null) {
                            throw new IllegalArgumentException("Failed to write manifest.json");
                        }
                        try {
                            vfy vfyVarO6 = r8.a.o();
                            eaz eazVar10 = r8.b;
                            ruw ruwVar11 = lvwVar5.c;
                            str.getClass();
                            vfyVarO6.y(eazVar10, ruwVar11, new hvw(str));
                            str2 = "logExport_writeSessionData";
                            ofy ofyVar5 = r9.a;
                            eaz eazVar11 = r9.b;
                            ruw ruwVar12 = new ruw("logExport_writeSessionData", r9.c);
                            lvwVar7 = new lvw(ofyVar5, eazVar11, ruwVar12);
                            r9.a.o().n(eazVar11, ruwVar12, new hvw("logExport_writeSessionData"));
                            try {
                                zdk zdkVar2 = (zdk) r13.d;
                                this.h = lvwVar3;
                                this.i = r14;
                                this.j = r13;
                                this.k = r11;
                                this.l = r9;
                                this.m = file2;
                                this.n = file;
                                this.o = r9;
                                this.p = "logExport_writeSessionData";
                                this.q = lvwVar7;
                                this.r = (byte) 2;
                                objK1 = ln1.K0((io6) zdkVar2.d, new wxo(file2, zdkVar2, z2 ? 1 : 0, (byte) 10), this);
                                if (objK1 != vo6Var) {
                                    r7 = r9;
                                    file3 = file;
                                    r15 = r13;
                                    lvwVar9 = lvwVar3;
                                    r10 = r9;
                                    r11 = r11;
                                    r18 = r14;
                                    if (objK1 == null) {
                                        throw new IllegalArgumentException("Failed to write sessionData.json");
                                    }
                                    vfy vfyVarO7 = r7.a.o();
                                    eaz eazVar12 = r7.b;
                                    ruw ruwVar13 = lvwVar7.c;
                                    str2.getClass();
                                    vfyVarO7.y(eazVar12, ruwVar13, new hvw(str2));
                                    str3 = "logExport_writeGpx";
                                    ofy ofyVar6 = r10.a;
                                    eaz eazVar13 = r10.b;
                                    ruw ruwVar14 = new ruw("logExport_writeGpx", r10.c);
                                    lvwVar10 = new lvw(ofyVar6, eazVar13, ruwVar14);
                                    r10.a.o().n(eazVar13, ruwVar14, new hvw("logExport_writeGpx"));
                                    xme xmeVar2 = (xme) r15.e;
                                    this.h = lvwVar9;
                                    this.i = r18;
                                    this.j = r15;
                                    this.k = r11;
                                    this.l = r10;
                                    this.m = file2;
                                    this.n = file3;
                                    this.o = r10;
                                    this.p = "logExport_writeGpx";
                                    this.q = lvwVar10;
                                    this.r = (byte) 3;
                                    objK2 = ln1.K0((io6) xmeVar2.d, new wxo(file2, xmeVar2, z3 ? 1 : 0, (byte) 6), this);
                                    if (objK2 != vo6Var) {
                                        ?? r27 = r15;
                                        file4 = file2;
                                        r110 = r11;
                                        r111 = r27;
                                        r19 = r10;
                                        r20 = r18;
                                        r21 = r10;
                                        if (objK2 != null) {
                                            throw new IllegalArgumentException("Failed to write gpx recordings");
                                        }
                                        vfy vfyVarO8 = r19.a.o();
                                        eaz eazVar14 = r19.b;
                                        ruw ruwVar15 = lvwVar10.c;
                                        str3.getClass();
                                        vfyVarO8.y(eazVar14, ruwVar15, new hvw(str3));
                                        str4 = "logExport_writeAtzip";
                                        ofy ofyVar7 = r21.a;
                                        eaz eazVar15 = r21.b;
                                        ruw ruwVar16 = new ruw("logExport_writeAtzip", r21.c);
                                        lvwVar11 = new lvw(ofyVar7, eazVar15, ruwVar16);
                                        r21.a.o().n(eazVar15, ruwVar16, new hvw("logExport_writeAtzip"));
                                        mpd mpdVar2 = (mpd) r111.f;
                                        this.h = lvwVar9;
                                        this.i = r20;
                                        this.j = r111;
                                        this.k = r110;
                                        this.l = null;
                                        this.m = null;
                                        this.n = null;
                                        this.o = r21;
                                        this.p = "logExport_writeAtzip";
                                        this.q = lvwVar11;
                                        this.r = (byte) 4;
                                        objZ = mpdVar2.z(lvwVar11, file3, file4, this);
                                        if (objZ != vo6Var) {
                                            lvwVar12 = lvwVar11;
                                            r3 = r21;
                                            r22 = r110;
                                            r23 = r111;
                                            lvwVar4 = lvwVar9;
                                            r24 = r20;
                                            fctVar = (File) objZ;
                                            if (fctVar == null) {
                                                throw new IllegalArgumentException("Failed to write atzip");
                                            }
                                            vfy vfyVarO9 = r3.a.o();
                                            eaz eazVar16 = r3.b;
                                            ruw ruwVar17 = lvwVar12.c;
                                            str4.getClass();
                                            vfyVarO9.y(eazVar16, ruwVar17, new hvw(str4));
                                            ect ectVar4 = gct.c;
                                            r4 = r22;
                                            r5 = r23;
                                            r6 = r24;
                                            thB = gct.b(fctVar);
                                            if (thB != null) {
                                                tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                                            }
                                            if (!(fctVar instanceof fct)) {
                                                obj2 = fctVar;
                                            }
                                            File file11 = (File) obj2;
                                            phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                                            return file11;
                                        }
                                    }
                                }
                                return vo6Var;
                            } catch (Throwable th3) {
                                th = th3;
                                r7 = r9;
                                r15 = r13;
                                r16 = r14;
                                lvwVar8 = lvwVar3;
                                vfy vfyVarO10 = r7.a.o();
                                eaz eazVar17 = r7.b;
                                ruw ruwVar18 = lvwVar7.c;
                                str2.getClass();
                                vfyVarO10.y(eazVar17, ruwVar18, new hvw(str2));
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            lvwVar = r11;
                            ect ectVar5 = gct.c;
                            fctVar = new fct(th);
                            r4 = lvwVar;
                            r5 = r13;
                            r6 = r14;
                            lvwVar4 = lvwVar3;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        lvwVar6 = lvwVar5;
                        r12 = r11;
                        try {
                            vfy vfyVarO11 = r8.a.o();
                            eaz eazVar18 = r8.b;
                            ruw ruwVar19 = lvwVar6.c;
                            str.getClass();
                            vfyVarO11.y(eazVar18, ruwVar19, new hvw(str));
                            throw th;
                        } catch (Throwable th6) {
                            th = th6;
                            lvwVar = r12;
                            ect ectVar6 = gct.c;
                            fctVar = new fct(th);
                            r4 = lvwVar;
                            r5 = r13;
                            r6 = r14;
                            lvwVar4 = lvwVar3;
                            thB = gct.b(fctVar);
                            if (thB != null) {
                                tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                            }
                            if (!(fctVar instanceof fct)) {
                                obj2 = fctVar;
                            }
                            File file12 = (File) obj2;
                            phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                            return file12;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    vfy vfyVarO12 = r8.a.o();
                    eaz eazVar19 = r8.b;
                    ruw ruwVar110 = lvwVar6.c;
                    str.getClass();
                    vfyVarO12.y(eazVar19, ruwVar110, new hvw(str));
                    throw th;
                }
            } else if (b == 2) {
                lvwVar7 = this.q;
                str2 = this.p;
                r7 = this.o;
                file3 = this.n;
                File file13 = this.m;
                lvw lvwVar14 = this.l;
                r11 = this.k;
                r15 = this.j;
                r16 = this.i;
                lvwVar8 = this.h;
                try {
                    hzg.W(obj);
                    file2 = file13;
                    r10 = lvwVar14;
                    r18 = r16;
                    lvwVar9 = lvwVar8;
                    objK1 = obj;
                    r7 = r7;
                    r11 = r11;
                    r15 = r15;
                    try {
                        if (objK1 == null) {
                            throw new IllegalArgumentException("Failed to write sessionData.json");
                        }
                        try {
                            vfy vfyVarO13 = r7.a.o();
                            eaz eazVar110 = r7.b;
                            ruw ruwVar111 = lvwVar7.c;
                            str2.getClass();
                            vfyVarO13.y(eazVar110, ruwVar111, new hvw(str2));
                            str3 = "logExport_writeGpx";
                            ofy ofyVar8 = r10.a;
                            eaz eazVar111 = r10.b;
                            ruw ruwVar112 = new ruw("logExport_writeGpx", r10.c);
                            lvwVar10 = new lvw(ofyVar8, eazVar111, ruwVar112);
                            r10.a.o().n(eazVar111, ruwVar112, new hvw("logExport_writeGpx"));
                            try {
                                xme xmeVar3 = (xme) r15.e;
                                this.h = lvwVar9;
                                this.i = r18;
                                this.j = r15;
                                this.k = r11;
                                this.l = r10;
                                this.m = file2;
                                this.n = file3;
                                this.o = r10;
                                this.p = "logExport_writeGpx";
                                this.q = lvwVar10;
                                this.r = (byte) 3;
                                objK2 = ln1.K0((io6) xmeVar3.d, new wxo(file2, xmeVar3, z3 ? 1 : 0, (byte) 6), this);
                                if (objK2 != vo6Var) {
                                    ?? r28 = r15;
                                    file4 = file2;
                                    r110 = r11;
                                    r111 = r28;
                                    r19 = r10;
                                    r20 = r18;
                                    r21 = r10;
                                    if (objK2 != null) {
                                        throw new IllegalArgumentException("Failed to write gpx recordings");
                                    }
                                    vfy vfyVarO14 = r19.a.o();
                                    eaz eazVar112 = r19.b;
                                    ruw ruwVar113 = lvwVar10.c;
                                    str3.getClass();
                                    vfyVarO14.y(eazVar112, ruwVar113, new hvw(str3));
                                    str4 = "logExport_writeAtzip";
                                    ofy ofyVar9 = r21.a;
                                    eaz eazVar113 = r21.b;
                                    ruw ruwVar114 = new ruw("logExport_writeAtzip", r21.c);
                                    lvwVar11 = new lvw(ofyVar9, eazVar113, ruwVar114);
                                    r21.a.o().n(eazVar113, ruwVar114, new hvw("logExport_writeAtzip"));
                                    mpd mpdVar3 = (mpd) r111.f;
                                    this.h = lvwVar9;
                                    this.i = r20;
                                    this.j = r111;
                                    this.k = r110;
                                    this.l = null;
                                    this.m = null;
                                    this.n = null;
                                    this.o = r21;
                                    this.p = "logExport_writeAtzip";
                                    this.q = lvwVar11;
                                    this.r = (byte) 4;
                                    objZ = mpdVar3.z(lvwVar11, file3, file4, this);
                                    if (objZ != vo6Var) {
                                        lvwVar12 = lvwVar11;
                                        r3 = r21;
                                        r22 = r110;
                                        r23 = r111;
                                        lvwVar4 = lvwVar9;
                                        r24 = r20;
                                        fctVar = (File) objZ;
                                        if (fctVar == null) {
                                            throw new IllegalArgumentException("Failed to write atzip");
                                        }
                                        vfy vfyVarO15 = r3.a.o();
                                        eaz eazVar114 = r3.b;
                                        ruw ruwVar115 = lvwVar12.c;
                                        str4.getClass();
                                        vfyVarO15.y(eazVar114, ruwVar115, new hvw(str4));
                                        ect ectVar7 = gct.c;
                                        r4 = r22;
                                        r5 = r23;
                                        r6 = r24;
                                        thB = gct.b(fctVar);
                                        if (thB != null) {
                                            tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                                        }
                                        if (!(fctVar instanceof fct)) {
                                            obj2 = fctVar;
                                        }
                                        File file14 = (File) obj2;
                                        phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                                        return file14;
                                    }
                                }
                                return vo6Var;
                            } catch (Throwable th8) {
                                th = th8;
                                r19 = r10;
                                r110 = r11;
                                r111 = r15;
                                r112 = r18;
                                vfy vfyVarO16 = r19.a.o();
                                eaz eazVar20 = r19.b;
                                ruw ruwVar20 = lvwVar10.c;
                                str3.getClass();
                                vfyVarO16.y(eazVar20, ruwVar20, new hvw(str3));
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            lvwVar = r11;
                            lvwVar3 = lvwVar9;
                            r17 = r15;
                            r14 = r18;
                            r13 = r17;
                            ect ectVar8 = gct.c;
                            fctVar = new fct(th);
                            r4 = lvwVar;
                            r5 = r13;
                            r6 = r14;
                            lvwVar4 = lvwVar3;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        ?? r114 = r18;
                        lvwVar8 = lvwVar9;
                        r16 = r114;
                        try {
                            vfy vfyVarO17 = r7.a.o();
                            eaz eazVar115 = r7.b;
                            ruw ruwVar116 = lvwVar7.c;
                            str2.getClass();
                            vfyVarO17.y(eazVar115, ruwVar116, new hvw(str2));
                            throw th;
                        } catch (Throwable th11) {
                            th = th11;
                            lvwVar = r11;
                            lvwVar3 = lvwVar8;
                            r14 = r16;
                            r17 = r15;
                            r13 = r17;
                            ect ectVar9 = gct.c;
                            fctVar = new fct(th);
                            r4 = lvwVar;
                            r5 = r13;
                            r6 = r14;
                            lvwVar4 = lvwVar3;
                            thB = gct.b(fctVar);
                            if (thB != null) {
                                tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                            }
                            if (!(fctVar instanceof fct)) {
                                obj2 = fctVar;
                            }
                            File file15 = (File) obj2;
                            phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                            return file15;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    vfy vfyVarO18 = r7.a.o();
                    eaz eazVar116 = r7.b;
                    ruw ruwVar117 = lvwVar7.c;
                    str2.getClass();
                    vfyVarO18.y(eazVar116, ruwVar117, new hvw(str2));
                    throw th;
                }
            } else if (b == 3) {
                lvwVar10 = this.q;
                str3 = this.p;
                r19 = this.o;
                File file16 = this.n;
                File file17 = this.m;
                lvw lvwVar15 = this.l;
                r110 = this.k;
                r111 = this.j;
                r112 = this.i;
                lvwVar9 = this.h;
                try {
                    hzg.W(obj);
                    file3 = file16;
                    r20 = r112;
                    file4 = file17;
                    objK2 = obj;
                    r19 = r19;
                    r21 = lvwVar15;
                    r110 = r110;
                    r111 = r111;
                    try {
                        if (objK2 != null) {
                            throw new IllegalArgumentException("Failed to write gpx recordings");
                        }
                        try {
                            vfy vfyVarO19 = r19.a.o();
                            eaz eazVar117 = r19.b;
                            ruw ruwVar118 = lvwVar10.c;
                            str3.getClass();
                            vfyVarO19.y(eazVar117, ruwVar118, new hvw(str3));
                            str4 = "logExport_writeAtzip";
                            ofy ofyVar10 = r21.a;
                            eaz eazVar118 = r21.b;
                            ruw ruwVar119 = new ruw("logExport_writeAtzip", r21.c);
                            lvwVar11 = new lvw(ofyVar10, eazVar118, ruwVar119);
                            r21.a.o().n(eazVar118, ruwVar119, new hvw("logExport_writeAtzip"));
                            try {
                                mpd mpdVar4 = (mpd) r111.f;
                                this.h = lvwVar9;
                                this.i = r20;
                                this.j = r111;
                                this.k = r110;
                                this.l = null;
                                this.m = null;
                                this.n = null;
                                this.o = r21;
                                this.p = "logExport_writeAtzip";
                                this.q = lvwVar11;
                                this.r = (byte) 4;
                                objZ = mpdVar4.z(lvwVar11, file3, file4, this);
                                if (objZ != vo6Var) {
                                    lvwVar12 = lvwVar11;
                                    r3 = r21;
                                    r22 = r110;
                                    r23 = r111;
                                    lvwVar4 = lvwVar9;
                                    r24 = r20;
                                    fctVar = (File) objZ;
                                    if (fctVar == null) {
                                        throw new IllegalArgumentException("Failed to write atzip");
                                    }
                                    vfy vfyVarO110 = r3.a.o();
                                    eaz eazVar119 = r3.b;
                                    ruw ruwVar1110 = lvwVar12.c;
                                    str4.getClass();
                                    vfyVarO110.y(eazVar119, ruwVar1110, new hvw(str4));
                                    ect ectVar10 = gct.c;
                                    r4 = r22;
                                    r5 = r23;
                                    r6 = r24;
                                    thB = gct.b(fctVar);
                                    if (thB != null) {
                                        tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                                    }
                                    if (!(fctVar instanceof fct)) {
                                        obj2 = fctVar;
                                    }
                                    File file18 = (File) obj2;
                                    phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                                    return file18;
                                }
                                return vo6Var;
                            } catch (Throwable th13) {
                                th = th13;
                                lvwVar12 = lvwVar11;
                                r3 = r21;
                                vfy vfyVarO20 = r3.a.o();
                                eaz eazVar21 = r3.b;
                                ruw ruwVar21 = lvwVar12.c;
                                str4.getClass();
                                vfyVarO20.y(eazVar21, ruwVar21, new hvw(str4));
                                throw th;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            r14 = r20;
                            lvwVar = r110;
                            r113 = r111;
                            lvwVar3 = lvwVar9;
                            r13 = r113;
                            try {
                                ect ectVar11 = gct.c;
                                fctVar = new fct(th);
                                r4 = lvwVar;
                                r5 = r13;
                                r6 = r14;
                                lvwVar4 = lvwVar3;
                            } catch (Throwable th15) {
                                th = th15;
                            }
                        }
                    } catch (Throwable th16) {
                        th = th16;
                        r112 = r20;
                        try {
                            vfy vfyVarO111 = r19.a.o();
                            eaz eazVar22 = r19.b;
                            ruw ruwVar22 = lvwVar10.c;
                            str3.getClass();
                            vfyVarO111.y(eazVar22, ruwVar22, new hvw(str3));
                            throw th;
                        } catch (Throwable th17) {
                            th = th17;
                            lvwVar = r110;
                            r14 = r112;
                            r113 = r111;
                            lvwVar3 = lvwVar9;
                            r13 = r113;
                            ect ectVar12 = gct.c;
                            fctVar = new fct(th);
                            r4 = lvwVar;
                            r5 = r13;
                            r6 = r14;
                            lvwVar4 = lvwVar3;
                            thB = gct.b(fctVar);
                            if (thB != null) {
                                tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                            }
                            if (!(fctVar instanceof fct)) {
                                obj2 = fctVar;
                            }
                            File file19 = (File) obj2;
                            phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                            return file19;
                        }
                    }
                } catch (Throwable th18) {
                    th = th18;
                    vfy vfyVarO112 = r19.a.o();
                    eaz eazVar23 = r19.b;
                    ruw ruwVar23 = lvwVar10.c;
                    str3.getClass();
                    vfyVarO112.y(eazVar23, ruwVar23, new hvw(str3));
                    throw th;
                }
            } else {
                if (b != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lvwVar12 = this.q;
                str4 = this.p;
                r3 = this.o;
                lvw lvwVar16 = this.k;
                sb60 sb60Var = this.j;
                String str5 = this.i;
                lvwVar4 = this.h;
                try {
                    hzg.W(obj);
                    objZ = obj;
                    r3 = r3;
                    r22 = lvwVar16;
                    r23 = sb60Var;
                    r24 = str5;
                    fctVar = (File) objZ;
                    if (fctVar == null) {
                        throw new IllegalArgumentException("Failed to write atzip");
                    }
                    vfy vfyVarO113 = r3.a.o();
                    eaz eazVar1110 = r3.b;
                    ruw ruwVar1111 = lvwVar12.c;
                    str4.getClass();
                    vfyVarO113.y(eazVar1110, ruwVar1111, new hvw(str4));
                    ect ectVar13 = gct.c;
                    r4 = r22;
                    r5 = r23;
                    r6 = r24;
                    try {
                        thB = gct.b(fctVar);
                        if (thB != null) {
                            tfj.k(((ofy) r5.g).a(), "LogExportArchiver", "Failed to build log export archive", thB, null, null, 24);
                        }
                        if (!(fctVar instanceof fct)) {
                            obj2 = fctVar;
                        }
                        File file110 = (File) obj2;
                        phd.l(r6, r6, lvwVar4.a.o(), lvwVar4.b, r4.c);
                        return file110;
                    } catch (Throwable th19) {
                        th = th19;
                        lvwVar = r4;
                        r14 = r6;
                        lvwVar3 = lvwVar4;
                    }
                } catch (Throwable th20) {
                    th = th20;
                    vfy vfyVarO21 = r3.a.o();
                    eaz eazVar24 = r3.b;
                    ruw ruwVar24 = lvwVar12.c;
                    str4.getClass();
                    vfyVarO21.y(eazVar24, ruwVar24, new hvw(str4));
                    throw th;
                }
            }
        } catch (Throwable th21) {
            th = th21;
            lvwVar = 3;
            r13 = 2;
            r14 = 1;
            lvwVar3 = lvwVar2;
        }
        phd.l(r14, r14, lvwVar3.a.o(), lvwVar3.b, lvwVar.c);
        throw th;
    }
}
