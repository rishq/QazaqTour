package com.userleap.internal.data;

import com.google.gson.Gson;
import defpackage.g3t;
import defpackage.jg3;
import defpackage.mi30;
import defpackage.phd;
import defpackage.u;
import defpackage.yjx;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\b\u0081\b\u0018\u0000 J2\u00020\u0001:\u0001KB\u0083\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b&\u0010'J\u008c\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0017J\u001a\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b5\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b8\u0010\u0019R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00106\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010;R\"\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00106\u001a\u0004\b<\u0010\u001e\"\u0004\b=\u0010;R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b?\u0010#R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010@\u001a\u0004\bA\u0010%\"\u0004\bB\u0010CR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010D\u001a\u0004\bE\u0010'\"\u0004\bF\u0010GR\u0013\u0010I\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bH\u0010\u0019¨\u0006L"}, d2 = {"Lcom/userleap/internal/data/ReplayRequest;", "", "", "surveyId", "", "responseGroupUid", "", "hasQuestions", "uploadId", "", "seconds", "replayType", "lookBackSeconds", "lookAheadSeconds", "Lcom/userleap/internal/data/GenerateVideoUploadUrlPayload;", "generateVideoUploadUrlPayload", "Ljava/net/URL;", "sessionRecordingFileUrl", "Lmi30;", "sessionRecorderOutcome", "<init>", "(ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;JLjava/lang/String;JJLcom/userleap/internal/data/GenerateVideoUploadUrlPayload;Ljava/net/URL;Lmi30;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "()J", "component6", "component7", "component8", "component9", "()Lcom/userleap/internal/data/GenerateVideoUploadUrlPayload;", "component10", "()Ljava/net/URL;", "component11", "()Lmi30;", "copy", "(ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;JLjava/lang/String;JJLcom/userleap/internal/data/GenerateVideoUploadUrlPayload;Ljava/net/URL;Lmi30;)Lcom/userleap/internal/data/ReplayRequest;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getSurveyId", "Ljava/lang/String;", "getResponseGroupUid", "Ljava/lang/Boolean;", "getHasQuestions", "getUploadId", "J", "getSeconds", "getReplayType", "getLookBackSeconds", "setLookBackSeconds", "(J)V", "getLookAheadSeconds", "setLookAheadSeconds", "Lcom/userleap/internal/data/GenerateVideoUploadUrlPayload;", "getGenerateVideoUploadUrlPayload", "Ljava/net/URL;", "getSessionRecordingFileUrl", "setSessionRecordingFileUrl", "(Ljava/net/URL;)V", "Lmi30;", "getSessionRecorderOutcome", "setSessionRecorderOutcome", "(Lmi30;)V", "getGenerateVideoUploadUrlPayloadAsJsonString", "generateVideoUploadUrlPayloadAsJsonString", "Companion", "g3t", "userleap_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ReplayRequest {
    public static final g3t Companion = new g3t();
    private final GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload;
    private final Boolean hasQuestions;
    private long lookAheadSeconds;
    private long lookBackSeconds;
    private final String replayType;
    private final String responseGroupUid;
    private final long seconds;
    private transient mi30 sessionRecorderOutcome;
    private URL sessionRecordingFileUrl;
    private final int surveyId;
    private final String uploadId;

    public /* synthetic */ ReplayRequest(int i, String str, Boolean bool, String str2, long j, String str3, long j2, long j3, GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload, URL url, mi30 mi30Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? 0L : j, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? 0L : j2, (i2 & 128) == 0 ? j3 : 0L, (i2 & 256) != 0 ? null : generateVideoUploadUrlPayload, (i2 & 512) != 0 ? null : url, (i2 & 1024) != 0 ? null : mi30Var);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSurveyId() {
        return this.surveyId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final URL getSessionRecordingFileUrl() {
        return this.sessionRecordingFileUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final mi30 getSessionRecorderOutcome() {
        return this.sessionRecorderOutcome;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponseGroupUid() {
        return this.responseGroupUid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHasQuestions() {
        return this.hasQuestions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUploadId() {
        return this.uploadId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReplayType() {
        return this.replayType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getLookBackSeconds() {
        return this.lookBackSeconds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLookAheadSeconds() {
        return this.lookAheadSeconds;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final GenerateVideoUploadUrlPayload getGenerateVideoUploadUrlPayload() {
        return this.generateVideoUploadUrlPayload;
    }

    public final ReplayRequest copy(int surveyId, String responseGroupUid, Boolean hasQuestions, String uploadId, long seconds, String replayType, long lookBackSeconds, long lookAheadSeconds, GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload, URL sessionRecordingFileUrl, mi30 sessionRecorderOutcome) {
        return new ReplayRequest(surveyId, responseGroupUid, hasQuestions, uploadId, seconds, replayType, lookBackSeconds, lookAheadSeconds, generateVideoUploadUrlPayload, sessionRecordingFileUrl, sessionRecorderOutcome);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplayRequest)) {
            return false;
        }
        ReplayRequest replayRequest = (ReplayRequest) other;
        return this.surveyId == replayRequest.surveyId && Intrinsics.f(this.responseGroupUid, replayRequest.responseGroupUid) && Intrinsics.f(this.hasQuestions, replayRequest.hasQuestions) && Intrinsics.f(this.uploadId, replayRequest.uploadId) && this.seconds == replayRequest.seconds && Intrinsics.f(this.replayType, replayRequest.replayType) && this.lookBackSeconds == replayRequest.lookBackSeconds && this.lookAheadSeconds == replayRequest.lookAheadSeconds && Intrinsics.f(this.generateVideoUploadUrlPayload, replayRequest.generateVideoUploadUrlPayload) && Intrinsics.f(this.sessionRecordingFileUrl, replayRequest.sessionRecordingFileUrl) && Intrinsics.f(this.sessionRecorderOutcome, replayRequest.sessionRecorderOutcome);
    }

    public final GenerateVideoUploadUrlPayload getGenerateVideoUploadUrlPayload() {
        return this.generateVideoUploadUrlPayload;
    }

    public final String getGenerateVideoUploadUrlPayloadAsJsonString() {
        GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload = this.generateVideoUploadUrlPayload;
        if (generateVideoUploadUrlPayload != null) {
            return new Gson().toJson(generateVideoUploadUrlPayload);
        }
        return null;
    }

    public final Boolean getHasQuestions() {
        return this.hasQuestions;
    }

    public final long getLookAheadSeconds() {
        return this.lookAheadSeconds;
    }

    public final long getLookBackSeconds() {
        return this.lookBackSeconds;
    }

    public final String getReplayType() {
        return this.replayType;
    }

    public final String getResponseGroupUid() {
        return this.responseGroupUid;
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public final mi30 getSessionRecorderOutcome() {
        return this.sessionRecorderOutcome;
    }

    public final URL getSessionRecordingFileUrl() {
        return this.sessionRecordingFileUrl;
    }

    public final int getSurveyId() {
        return this.surveyId;
    }

    public final String getUploadId() {
        return this.uploadId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.surveyId) * 31;
        String str = this.responseGroupUid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hasQuestions;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.uploadId;
        int iB = u.b((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.seconds);
        String str3 = this.replayType;
        int iB2 = u.b(u.b((iB + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.lookBackSeconds), 31, this.lookAheadSeconds);
        GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload = this.generateVideoUploadUrlPayload;
        int iHashCode4 = (iB2 + (generateVideoUploadUrlPayload == null ? 0 : generateVideoUploadUrlPayload.hashCode())) * 31;
        URL url = this.sessionRecordingFileUrl;
        int iHashCode5 = (iHashCode4 + (url == null ? 0 : url.hashCode())) * 31;
        mi30 mi30Var = this.sessionRecorderOutcome;
        return iHashCode5 + (mi30Var != null ? mi30Var.hashCode() : 0);
    }

    public final void setLookAheadSeconds(long j) {
        this.lookAheadSeconds = j;
    }

    public final void setLookBackSeconds(long j) {
        this.lookBackSeconds = j;
    }

    public final void setSessionRecorderOutcome(mi30 mi30Var) {
        this.sessionRecorderOutcome = mi30Var;
    }

    public final void setSessionRecordingFileUrl(URL url) {
        this.sessionRecordingFileUrl = url;
    }

    public String toString() {
        int i = this.surveyId;
        String str = this.responseGroupUid;
        Boolean bool = this.hasQuestions;
        String str2 = this.uploadId;
        long j = this.seconds;
        String str3 = this.replayType;
        long j2 = this.lookBackSeconds;
        long j3 = this.lookAheadSeconds;
        GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload = this.generateVideoUploadUrlPayload;
        URL url = this.sessionRecordingFileUrl;
        mi30 mi30Var = this.sessionRecorderOutcome;
        StringBuilder sbM = yjx.m(i, "ReplayRequest(surveyId=", ", responseGroupUid=", str, ", hasQuestions=");
        phd.m(sbM, bool, ", uploadId=", str2, ", seconds=");
        jg3.j(j, ", replayType=", str3, sbM);
        u.B(j2, ", lookBackSeconds=", ", lookAheadSeconds=", sbM);
        sbM.append(j3);
        sbM.append(", generateVideoUploadUrlPayload=");
        sbM.append(generateVideoUploadUrlPayload);
        sbM.append(", sessionRecordingFileUrl=");
        sbM.append(url);
        sbM.append(", sessionRecorderOutcome=");
        sbM.append(mi30Var);
        sbM.append(")");
        return sbM.toString();
    }

    public ReplayRequest(int i, String str, Boolean bool, String str2, long j, String str3, long j2, long j3, GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload, URL url, mi30 mi30Var) {
        this.surveyId = i;
        this.responseGroupUid = str;
        this.hasQuestions = bool;
        this.uploadId = str2;
        this.seconds = j;
        this.replayType = str3;
        this.lookBackSeconds = j2;
        this.lookAheadSeconds = j3;
        this.generateVideoUploadUrlPayload = generateVideoUploadUrlPayload;
        this.sessionRecordingFileUrl = url;
        this.sessionRecorderOutcome = mi30Var;
    }

    public ReplayRequest() {
        this(0, null, null, null, 0L, null, 0L, 0L, null, null, null, 2047, null);
    }
}
