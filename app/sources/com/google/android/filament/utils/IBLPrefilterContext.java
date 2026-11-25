package com.google.android.filament.utils;

import com.google.android.filament.Engine;
import com.google.android.filament.Texture;
import defpackage.k530;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class IBLPrefilterContext {
    private long mNativeObject;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class EquirectangularToCubemap {
        private long mNativeObject;

        public EquirectangularToCubemap(IBLPrefilterContext iBLPrefilterContext) {
            this.mNativeObject = IBLPrefilterContext.nCreateEquirectHelper(iBLPrefilterContext.getNativeObject());
        }

        public void destroy() {
            IBLPrefilterContext.nDestroyEquirectHelper(getNativeObject());
            this.mNativeObject = 0L;
        }

        public long getNativeObject() {
            long j = this.mNativeObject;
            if (j != 0) {
                return j;
            }
            k530.f("Calling method on destroyed EquirectangularToCubemap");
            return 0L;
        }

        public Texture run(Texture texture) {
            return new Texture(IBLPrefilterContext.nEquirectHelperRun(getNativeObject(), texture.getNativeObject()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SpecularFilter {
        private long mNativeObject;

        public SpecularFilter(IBLPrefilterContext iBLPrefilterContext) {
            this.mNativeObject = IBLPrefilterContext.nCreateSpecularFilter(iBLPrefilterContext.getNativeObject());
        }

        public void destroy() {
            IBLPrefilterContext.nDestroySpecularFilter(getNativeObject());
            this.mNativeObject = 0L;
        }

        public long getNativeObject() {
            long j = this.mNativeObject;
            if (j != 0) {
                return j;
            }
            k530.f("Calling method on destroyed SpecularFilter");
            return 0L;
        }

        public Texture run(Texture texture) {
            return new Texture(IBLPrefilterContext.nSpecularFilterRun(getNativeObject(), texture.getNativeObject()));
        }
    }

    public IBLPrefilterContext(Engine engine) {
        long jNCreate = nCreate(engine.getNativeObject());
        this.mNativeObject = jNCreate;
        if (jNCreate != 0) {
            return;
        }
        k530.f("Couldn't create IBLPrefilterContext");
        throw null;
    }

    private static native long nCreate(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateEquirectHelper(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateSpecularFilter(long j);

    private static native void nDestroy(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nDestroyEquirectHelper(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nDestroySpecularFilter(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nEquirectHelperRun(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nSpecularFilterRun(long j, long j2);

    public void destroy() {
        nDestroy(getNativeObject());
        this.mNativeObject = 0L;
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed IBLPrefilterContext");
        return 0L;
    }
}
