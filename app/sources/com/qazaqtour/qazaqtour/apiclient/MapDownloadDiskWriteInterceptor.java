package com.qazaqtour.qazaqtour.apiclient;

import com.google.gson.Gson;
import defpackage.avd;
import defpackage.c82;
import defpackage.de5;
import defpackage.e74;
import defpackage.evy;
import defpackage.fbu;
import defpackage.fm3;
import defpackage.i1k;
import defpackage.i1s;
import defpackage.j1k;
import defpackage.j1s;
import defpackage.jbt;
import defpackage.kbt;
import defpackage.mvg;
import defpackage.myh;
import defpackage.n6t;
import defpackage.nvg;
import defpackage.pbt;
import defpackage.qoi;
import defpackage.rog;
import defpackage.t3o;
import defpackage.tsw;
import defpackage.tvu;
import defpackage.u;
import defpackage.usk;
import defpackage.vbh;
import defpackage.vkf;
import defpackage.w1s;
import defpackage.xm3;
import defpackage.xvh;
import defpackage.y;
import defpackage.ym3;
import io.ktor.sse.ServerSentEventKt;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.UUID;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0004\u0017\u0018\u0019\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor;", "Lnvg;", "Lj1k;", "mapLayerDownloadTileStatusWorker", "Ljava/io/File;", "temporaryFileDirectory", "Lcom/google/gson/Gson;", "gson", "<init>", "(Lj1k;Ljava/io/File;Lcom/google/gson/Gson;)V", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "Lj1k;", "getMapLayerDownloadTileStatusWorker", "()Lj1k;", "Ljava/io/File;", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "Companion", "DownloadResult", "FileSource", "FileDownloadResponseBody", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapDownloadDiskWriteInterceptor implements nvg {
    public static final String HEADER_ESTIMATED_BYTES = "X-AT-ESTIMATED-BYTES";
    public static final String HEADER_LAYER_UID = "X-AT-LAYER-UID";
    public static final String HEADER_MAP_LAYER_DOWNLOAD_LOCAL_ID = "X-AT-MAP-LAYER-DOWNLOAD-LOCAL-ID";
    public static final String HEADER_MAP_LOCAL_ID = "X-AT-MAP-LOCAL-ID";
    private static final String TAG = "MapDownloadDiskWriteInterceptor";
    private final Gson gson;
    private final j1k mapLayerDownloadTileStatusWorker;
    private final File temporaryFileDirectory;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b#\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R\u001b\u00101\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u001c¨\u00062"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$FileDownloadResponseBody;", "Lpbt;", "originalResponseBody", "Lj1k;", "mapLayerDownloadTileStatusWorker", "", "estimatedBytes", "mapLocalId", "mapLayerDownloadLocalId", "", "layerUid", "Ljava/io/File;", "temporaryFile", "Lcom/google/gson/Gson;", "gson", "<init>", "(Lpbt;Lj1k;JJJLjava/lang/String;Ljava/io/File;Lcom/google/gson/Gson;)V", "Ltsw;", "originalSource", "wrapSource", "(Ltsw;)Ltsw;", "contentLength", "()J", "Lusk;", "contentType", "()Lusk;", "Lym3;", "source", "()Lym3;", "Lpbt;", "Lj1k;", "getMapLayerDownloadTileStatusWorker", "()Lj1k;", "J", "getEstimatedBytes", "getMapLocalId", "getMapLayerDownloadLocalId", "Ljava/lang/String;", "getLayerUid", "()Ljava/lang/String;", "Ljava/io/File;", "getTemporaryFile", "()Ljava/io/File;", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "bufferedSource$delegate", "Lxvh;", "getBufferedSource", "bufferedSource", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class FileDownloadResponseBody extends pbt {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: bufferedSource$delegate, reason: from kotlin metadata */
        private final xvh bufferedSource;
        private final long estimatedBytes;
        private final Gson gson;
        private final String layerUid;
        private final long mapLayerDownloadLocalId;
        private final j1k mapLayerDownloadTileStatusWorker;
        private final long mapLocalId;
        private final pbt originalResponseBody;
        private final File temporaryFile;

        public FileDownloadResponseBody(pbt pbtVar, j1k j1kVar, long j, long j2, long j3, String str, File file, Gson gson) {
            pbtVar.getClass();
            j1kVar.getClass();
            str.getClass();
            file.getClass();
            gson.getClass();
            this.originalResponseBody = pbtVar;
            this.mapLayerDownloadTileStatusWorker = j1kVar;
            this.estimatedBytes = j;
            this.mapLocalId = j2;
            this.mapLayerDownloadLocalId = j3;
            this.layerUid = str;
            this.temporaryFile = file;
            this.gson = gson;
            this.bufferedSource = myh.b(new rog(this, (byte) 29));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ym3 bufferedSource_delegate$lambda$0(FileDownloadResponseBody fileDownloadResponseBody) {
            return vbh.j(fileDownloadResponseBody.wrapSource(fileDownloadResponseBody.originalResponseBody.source()));
        }

        private final tsw wrapSource(tsw originalSource) {
            long jContentLength = this.originalResponseBody.contentLength() != -1 ? this.originalResponseBody.contentLength() : this.estimatedBytes;
            long j = this.estimatedBytes;
            StringBuilder sbP = fbu.p(jContentLength, "Response - content Expected: ", " vs ");
            sbP.append(j);
            y.e(MapDownloadDiskWriteInterceptor.TAG, sbP.toString());
            return new FileSource(originalSource, this.mapLayerDownloadTileStatusWorker, jContentLength, this.mapLocalId, this.mapLayerDownloadLocalId, this.layerUid, this.temporaryFile, this.gson);
        }

        @Override // defpackage.pbt
        public long contentLength() {
            return this.originalResponseBody.contentLength();
        }

        @Override // defpackage.pbt
        public usk contentType() {
            return this.originalResponseBody.contentType();
        }

        public final ym3 getBufferedSource() {
            return (ym3) this.bufferedSource.getValue();
        }

        public final long getEstimatedBytes() {
            return this.estimatedBytes;
        }

        public final Gson getGson() {
            return this.gson;
        }

        public final String getLayerUid() {
            return this.layerUid;
        }

        public final long getMapLayerDownloadLocalId() {
            return this.mapLayerDownloadLocalId;
        }

        public final j1k getMapLayerDownloadTileStatusWorker() {
            return this.mapLayerDownloadTileStatusWorker;
        }

        public final long getMapLocalId() {
            return this.mapLocalId;
        }

        public final File getTemporaryFile() {
            return this.temporaryFile;
        }

        @Override // defpackage.pbt
        public ym3 source() {
            return getBufferedSource();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001aR\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0017\u0010/\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00104\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010\u001aR\u001f\u0010A\u001a\n @*\u0004\u0018\u00010?0?8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$FileSource;", "Lavd;", "Ltsw;", "delegate", "Lj1k;", "mapLayerDownloadTileStatusWorker", "", "expectedBytes", "mapLocalId", "mapLayerDownloadLocalId", "", "layerUid", "Ljava/io/File;", "destinationFile", "Lcom/google/gson/Gson;", "gson", "<init>", "(Ltsw;Lj1k;JJJLjava/lang/String;Ljava/io/File;Lcom/google/gson/Gson;)V", "Lfm3;", "sink", "byteCount", "read", "(Lfm3;J)J", "Lj1k;", "getMapLayerDownloadTileStatusWorker", "()Lj1k;", "J", "getExpectedBytes", "()J", "getMapLocalId", "getMapLayerDownloadLocalId", "Ljava/lang/String;", "getLayerUid", "()Ljava/lang/String;", "Ljava/io/File;", "getDestinationFile", "()Ljava/io/File;", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "Lym3;", "bufferedDelegate", "Lym3;", "totalBytesRead", "", "lastDownloadFraction", "F", "buffer", "Lfm3;", "getBuffer", "()Lfm3;", "Lxm3;", "fileSink", "Lxm3;", "getFileSink", "()Lxm3;", "", "streamExhausted", "Z", "Li1k;", "tileStatusUpdateNotification", "Li1k;", "lastFlushBytes", "Ljava/security/MessageDigest;", "kotlin.jvm.PlatformType", "encoder", "Ljava/security/MessageDigest;", "getEncoder", "()Ljava/security/MessageDigest;", "", "byteArray", "[B", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class FileSource extends avd {
        public static final int $stable = 8;
        private final fm3 buffer;
        private final ym3 bufferedDelegate;
        private final byte[] byteArray;
        private final File destinationFile;
        private final MessageDigest encoder;
        private final long expectedBytes;
        private final xm3 fileSink;
        private final Gson gson;
        private float lastDownloadFraction;
        private long lastFlushBytes;
        private final String layerUid;
        private final long mapLayerDownloadLocalId;
        private final j1k mapLayerDownloadTileStatusWorker;
        private final long mapLocalId;
        private boolean streamExhausted;
        private final i1k tileStatusUpdateNotification;
        private long totalBytesRead;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileSource(tsw tswVar, j1k j1kVar, long j, long j2, long j3, String str, File file, Gson gson) {
            super(tswVar);
            tswVar.getClass();
            j1kVar.getClass();
            str.getClass();
            file.getClass();
            gson.getClass();
            this.mapLayerDownloadTileStatusWorker = j1kVar;
            this.expectedBytes = j;
            this.mapLocalId = j2;
            this.mapLayerDownloadLocalId = j3;
            this.layerUid = str;
            this.destinationFile = file;
            this.gson = gson;
            this.bufferedDelegate = new j1s(tswVar);
            this.buffer = new fm3();
            Logger logger = t3o.a;
            this.fileSink = new i1s(new c82(new FileOutputStream(file, false), new evy()));
            this.tileStatusUpdateNotification = new i1k(j2, j3, str);
            this.encoder = MessageDigest.getInstance("MD5");
            this.byteArray = new byte[3145728];
        }

        public final fm3 getBuffer() {
            return this.buffer;
        }

        public final File getDestinationFile() {
            return this.destinationFile;
        }

        public final MessageDigest getEncoder() {
            return this.encoder;
        }

        public final long getExpectedBytes() {
            return this.expectedBytes;
        }

        public final xm3 getFileSink() {
            return this.fileSink;
        }

        public final Gson getGson() {
            return this.gson;
        }

        public final String getLayerUid() {
            return this.layerUid;
        }

        public final long getMapLayerDownloadLocalId() {
            return this.mapLayerDownloadLocalId;
        }

        public final j1k getMapLayerDownloadTileStatusWorker() {
            return this.mapLayerDownloadTileStatusWorker;
        }

        public final long getMapLocalId() {
            return this.mapLocalId;
        }

        @Override // defpackage.avd, defpackage.tsw
        public long read(fm3 sink, long byteCount) throws EOFException {
            sink.getClass();
            long j = this.mapLocalId;
            long j2 = this.mapLayerDownloadLocalId;
            String str = this.layerUid;
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            sb.append(" - ");
            sb.append(j2);
            String strQ = u.q(sb, " - ", str, ServerSentEventKt.SPACE);
            if (this.streamExhausted) {
                y.e(MapDownloadDiskWriteInterceptor.TAG, strQ.concat("Stream exhausted - return -1"));
                return -1L;
            }
            this.buffer.a();
            int i = this.bufferedDelegate.read(this.byteArray, 0, 3145728);
            byte b = 1;
            if (i == -1) {
                this.fileSink.flush();
                this.fileSink.close();
                y.e(MapDownloadDiskWriteInterceptor.TAG, strQ + "Source exhausted - returning " + this.destinationFile.getAbsolutePath());
                this.streamExhausted = true;
                String string = new BigInteger(1, this.encoder.digest()).toString(16);
                String absolutePath = this.destinationFile.getAbsolutePath();
                absolutePath.getClass();
                long j3 = this.totalBytesRead;
                string.getClass();
                DownloadResult.DownloadSuccess downloadSuccess = new DownloadResult.DownloadSuccess(absolutePath, j3, string);
                String absolutePath2 = this.destinationFile.getAbsolutePath();
                absolutePath2.getClass();
                byte[] bytes = absolutePath2.getBytes(Charsets.UTF_8);
                bytes.getClass();
                String json = this.gson.toJson(downloadSuccess);
                json.getClass();
                Charset charsetDefaultCharset = Charset.defaultCharset();
                charsetDefaultCharset.getClass();
                sink.T(json, 0, json.length(), charsetDefaultCharset);
                return bytes.length;
            }
            this.encoder.update(this.byteArray, 0, i);
            this.fileSink.write(this.byteArray, 0, i);
            long j4 = this.totalBytesRead + (i == -1 ? 0L : i);
            this.totalBytesRead = j4;
            if (j4 - this.lastFlushBytes > 10000000) {
                this.fileSink.flush();
                y.e(MapDownloadDiskWriteInterceptor.TAG, strQ + "Flushed.  " + this.totalBytesRead + " total bytes - " + this.expectedBytes + " - " + this.tileStatusUpdateNotification.a() + " - " + i);
                j4 = this.totalBytesRead;
                this.lastFlushBytes = j4;
            }
            float fMin = Math.min(0.85f, j4 / this.expectedBytes);
            if (fMin - this.lastDownloadFraction > 0.01f) {
                this.lastDownloadFraction = fMin;
                this.tileStatusUpdateNotification.e = Float.valueOf(fMin);
                j1k j1kVar = this.mapLayerDownloadTileStatusWorker;
                i1k i1kVar = this.tileStatusUpdateNotification;
                j1kVar.getClass();
                new de5(new qoi(j1kVar, i1kVar, (byte) 3), b).k(tvu.a).i(new e74((byte) 1));
            }
            return 0L;
        }
    }

    public MapDownloadDiskWriteInterceptor(j1k j1kVar, File file, Gson gson) {
        j1kVar.getClass();
        file.getClass();
        gson.getClass();
        this.mapLayerDownloadTileStatusWorker = j1kVar;
        this.temporaryFileDirectory = file;
        this.gson = gson;
    }

    public final Gson getGson() {
        return this.gson;
    }

    public final j1k getMapLayerDownloadTileStatusWorker() {
        return this.mapLayerDownloadTileStatusWorker;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        Long lP0;
        Long lP1;
        Long lP2;
        chain.getClass();
        w1s w1sVar = (w1s) chain;
        n6t n6tVar = w1sVar.e;
        kbt kbtVarB = w1sVar.b(n6tVar);
        n6tVar.getClass();
        vkf vkfVar = n6tVar.c;
        String strF = vkfVar.f(HEADER_ESTIMATED_BYTES);
        long jLongValue = (strF == null || (lP2 = StringsKt.p0(10, strF)) == null) ? -1L : lP2.longValue();
        String strF2 = vkfVar.f(HEADER_MAP_LOCAL_ID);
        long jLongValue2 = 0;
        long jLongValue3 = (strF2 == null || (lP1 = StringsKt.p0(10, strF2)) == null) ? 0L : lP1.longValue();
        String strF3 = vkfVar.f(HEADER_MAP_LAYER_DOWNLOAD_LOCAL_ID);
        if (strF3 != null && (lP0 = StringsKt.p0(10, strF3)) != null) {
            jLongValue2 = lP0.longValue();
        }
        long j = jLongValue2;
        String strF4 = vkfVar.f(HEADER_LAYER_UID);
        if (strF4 == null) {
            strF4 = "";
        }
        String str = jLongValue3 + "-" + strF4 + "-" + UUID.randomUUID();
        if (this.temporaryFileDirectory.mkdirs()) {
            y.e(TAG, "Created directory for downloads: " + this.temporaryFileDirectory);
        }
        File file = new File(this.temporaryFileDirectory, str.concat(".zip"));
        y.e(TAG, "Temporary file: " + file);
        pbt pbtVar = kbtVarB.h;
        if (pbtVar == null) {
            return kbtVarB;
        }
        jbt jbtVarC = kbtVarB.c();
        jbtVarC.g = new FileDownloadResponseBody(pbtVar, this.mapLayerDownloadTileStatusWorker, jLongValue, jLongValue3, j, strF4, file, this.gson);
        return jbtVarC.a();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007Ê\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0000¨\u0006\b"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$DownloadResult;", "", "<init>", "()V", "DownloadSuccess", "DownloadFailure", "Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$DownloadResult$DownloadFailure;", "Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$DownloadResult$DownloadSuccess;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class DownloadResult {
        public static final int $stable = 8;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$DownloadResult$DownloadFailure;", "Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$DownloadResult;", "<init>", "()V", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class DownloadFailure extends DownloadResult {
            public static final int $stable = 0;
            public static final DownloadFailure INSTANCE = new DownloadFailure();

            private DownloadFailure() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$DownloadResult$DownloadSuccess;", "Lcom/qazaqtour/qazaqtour/apiclient/MapDownloadDiskWriteInterceptor$DownloadResult;", "fileName", "", "totalSize", "", "md5", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getTotalSize", "()J", "getMd5", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class DownloadSuccess extends DownloadResult {
            public static final int $stable = 0;
            private final String fileName;
            private final String md5;
            private final long totalSize;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DownloadSuccess(String str, long j, String str2) {
                super(null);
                str.getClass();
                str2.getClass();
                this.fileName = str;
                this.totalSize = j;
                this.md5 = str2;
            }

            public static /* synthetic */ DownloadSuccess copy$default(DownloadSuccess downloadSuccess, String str, long j, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = downloadSuccess.fileName;
                }
                if ((i & 2) != 0) {
                    j = downloadSuccess.totalSize;
                }
                if ((i & 4) != 0) {
                    str2 = downloadSuccess.md5;
                }
                return downloadSuccess.copy(str, j, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getTotalSize() {
                return this.totalSize;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMd5() {
                return this.md5;
            }

            public final DownloadSuccess copy(String fileName, long totalSize, String md5) {
                fileName.getClass();
                md5.getClass();
                return new DownloadSuccess(fileName, totalSize, md5);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DownloadSuccess)) {
                    return false;
                }
                DownloadSuccess downloadSuccess = (DownloadSuccess) other;
                return Intrinsics.f(this.fileName, downloadSuccess.fileName) && this.totalSize == downloadSuccess.totalSize && Intrinsics.f(this.md5, downloadSuccess.md5);
            }

            public final String getFileName() {
                return this.fileName;
            }

            public final String getMd5() {
                return this.md5;
            }

            public final long getTotalSize() {
                return this.totalSize;
            }

            public int hashCode() {
                return this.md5.hashCode() + u.b(this.fileName.hashCode() * 31, 31, this.totalSize);
            }

            public String toString() {
                String str = this.fileName;
                long j = this.totalSize;
                return u.q(u.t(j, "DownloadSuccess(fileName=", str, ", totalSize="), ", md5=", this.md5, ")");
            }
        }

        public /* synthetic */ DownloadResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DownloadResult() {
        }
    }
}
