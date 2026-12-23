package com.ankai.coredvr;

import android.app.Application;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.os.Handler;
import android.os.MemoryFile;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p017d.C0107f;
import p000a.p004b.p017d.EnumC0104c;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p017d.p018g.InterfaceC0108a;
import p000a.p004b.p023f.C0161c;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDvr extends Handler implements InterfaceC0105d {

    /* JADX INFO: renamed from: a */
    public long f535a;

    /* JADX INFO: renamed from: c */
    public C0203c f537c;

    /* JADX INFO: renamed from: d */
    public C0204d f538d;

    /* JADX INFO: renamed from: e */
    public C0202b f539e;

    /* JADX INFO: renamed from: h */
    public int f542h;

    /* JADX INFO: renamed from: i */
    public DvrConfig f543i;

    /* JADX INFO: renamed from: j */
    public int f544j;

    /* JADX INFO: renamed from: k */
    public DvrStatus f545k;

    /* JADX INFO: renamed from: l */
    public int f546l;

    /* JADX INFO: renamed from: n */
    public C0107f f548n;

    /* JADX INFO: renamed from: o */
    public C0107f f549o;

    /* JADX INFO: renamed from: p */
    public InterfaceC0108a f550p;

    /* JADX INFO: renamed from: b */
    public DvrCallback f536b = new C0201a();

    /* JADX INFO: renamed from: f */
    public SparseArray<Surface> f540f = new SparseArray<>();

    /* JADX INFO: renamed from: m */
    public SparseArray<List<MediaItem>> f547m = new SparseArray<>();

    /* JADX INFO: renamed from: g */
    public DvrSettings f541g = new DvrSettings();

    public interface DvrCallback {
        void onBroken(String str);

        void onCaptureMjpegCompletion(String str);

        void onCaptureVideoCompletion(String str);

        void onCmdAny(int i, int i2, byte[] bArr);

        void onConnected();

        void onDisconnected();

        void onDownloadFileCompletion(String str);

        void onDownloadFileError(String str);

        void onDownloadFilePrepared(String str);

        void onDownloadFileProgress(int i, int i2);

        void onDownloadThumbnailCompletion(String str);

        void onDownloadThumbnailError(String str);

        void onDownloadThumbnailPrepared(String str);

        void onDvrRecording(int i, int i2);

        void onDvrSettingsJson(String str);

        void onDvrStatusJson(String str);

        int onEncodeStart(String str, int i, int i2, int i3, int i4);

        void onEncodeStop();

        void onEncodeStream(byte[] bArr, int i, long j);

        void onException();

        void onFirmwareEdition(String str);

        void onFirmwareVersion(String str);

        void onFormatTFCompletion();

        void onFormatTFPrepared();

        void onGSensorStatus(float f, float f2, float f3);

        void onH264Stream(byte[] bArr, int i, int i2, int i3, int i4);

        void onInitialized();

        void onLoadPlaybackCompletionJson(int i, String str);

        void onLoadPlaybackError(int i);

        void onLoadPlaybackExit(int i);

        void onLoadPlaybackPrepared(int i);

        void onPcmStream(byte[] bArr, int i, int i2);

        void onPlaybackPaused();

        void onPlaybackPlaying(int i, int i2);

        void onPlaybackStarted();

        void onPlaybackStopped();

        void onReviewHistoryJson(int i, long j, String str);

        void onShareSrcClosed();

        void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5);

        void onShareSrcUpdated();

        void onShareYUVClosed();

        void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5);

        void onShareYUVUpdated();

        void onSized(int i, int i2);

        void onUpgradeError(int i, String str);

        void onUpgradeExecute();

        void onUpgradeReady();

        void onUpgradeUpload(int i, int i2);
    }

    /* JADX INFO: renamed from: com.ankai.coredvr.AbstractDvr$a */
    public class C0201a implements DvrCallback {
        public C0201a() {
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onBroken(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(12, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onCaptureMjpegCompletion(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(10, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onCaptureVideoCompletion(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(11, str));
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onCmdAny(int i, int i2, byte[] bArr) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(33023, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), bArr}));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onConnected() {
            AbstractDvr.this.sendEmptyMessage(1);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDisconnected() {
            AbstractDvr.this.sendEmptyMessage(2);
            AbstractDvr.this.m556a();
            AbstractDvr.this.m558b();
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDownloadFileCompletion(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32786, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDownloadFileError(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32785, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDownloadFilePrepared(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32784, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDownloadFileProgress(int i, int i2) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32787, i, i2));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDownloadThumbnailCompletion(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32790, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDownloadThumbnailError(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32789, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDownloadThumbnailPrepared(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32788, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDvrRecording(int i, int i2) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32773, i, i2));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDvrSettingsJson(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32771, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onDvrStatusJson(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32772, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public int onEncodeStart(String str, int i, int i2, int i3, int i4) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            if (abstractDvr.f537c == null) {
                abstractDvr.f537c = new C0203c(str, i, i2, i3, i4, null);
            }
            return AbstractDvr.this.f537c.f562f;
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onEncodeStop() {
            C0203c c0203c = AbstractDvr.this.f537c;
            if (c0203c != null) {
                c0203c.m569a();
            }
            AbstractDvr.this.f537c = null;
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onEncodeStream(byte[] bArr, int i, long j) {
            C0203c c0203c = AbstractDvr.this.f537c;
            if (c0203c != null) {
                c0203c.m571a(bArr, i, j);
            }
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onException() {
            AbstractDvr.this.sendEmptyMessage(33008);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onFirmwareEdition(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32770, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onFirmwareVersion(String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32769, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onFormatTFCompletion() {
            AbstractDvr.this.sendEmptyMessage(32775);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onFormatTFPrepared() {
            AbstractDvr.this.sendEmptyMessage(32774);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onGSensorStatus(float f, float f2, float f3) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32796, new Object[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)}));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onH264Stream(byte[] bArr, int i, int i2, int i3, int i4) {
            AbstractDvr.this.m557a(bArr, i, i2, i3, i4);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onInitialized() {
            AbstractDvr.this.sendEmptyMessage(32768);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onLoadPlaybackCompletionJson(int i, String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32778, i, 0, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onLoadPlaybackError(int i) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32777, i, 0, null));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onLoadPlaybackExit(int i) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32779, i, 0, null));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onLoadPlaybackPrepared(int i) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32776, i, 0, null));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onPcmStream(byte[] bArr, int i, int i2) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            if (abstractDvr.f538d == null) {
                abstractDvr.f538d = new C0204d(i2, null);
            }
            AbstractDvr.this.f538d.m574a(bArr, i, i2);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onPlaybackPaused() {
            AbstractDvr.this.sendEmptyMessage(32782);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onPlaybackPlaying(int i, int i2) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32780, i, i2));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onPlaybackStarted() {
            AbstractDvr.this.sendEmptyMessage(32781);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onPlaybackStopped() {
            AbstractDvr.this.sendEmptyMessage(32783);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onReviewHistoryJson(int i, long j, String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32791, new Object[]{Integer.valueOf(i), Long.valueOf(j), str}));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onShareSrcClosed() {
            AbstractDvr.this.sendEmptyMessage(5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(4, new Object[]{parcelFileDescriptor, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)}));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onShareSrcUpdated() {
            AbstractDvr.this.sendEmptyMessage(6);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onShareYUVClosed() {
            AbstractDvr.this.sendEmptyMessage(8);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(7, new Object[]{parcelFileDescriptor, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)}));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onShareYUVUpdated() {
            AbstractDvr.this.sendEmptyMessage(9);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onSized(int i, int i2) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(3, i, i2));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onUpgradeError(int i, String str) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32792, i, 0, str));
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onUpgradeExecute() {
            AbstractDvr.this.sendEmptyMessage(32795);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onUpgradeReady() {
            AbstractDvr.this.sendEmptyMessage(32793);
        }

        @Override // com.ankai.coredvr.AbstractDvr.DvrCallback
        public void onUpgradeUpload(int i, int i2) {
            AbstractDvr abstractDvr = AbstractDvr.this;
            abstractDvr.sendMessage(abstractDvr.obtainMessage(32794, i, i2));
        }
    }

    /* JADX INFO: renamed from: com.ankai.coredvr.AbstractDvr$b */
    public static final class C0202b {

        /* JADX INFO: renamed from: d */
        public static final byte[] f552d = {0, 0, 1, 103, 77, 0, 41, -115, -115, 64, 60, 1, 19, -14, -62, 0, 0, 14, 16, 0, 2, -65, 32, 8, 0, 0, 0, 0, 0, 0, 0, 0};

        /* JADX INFO: renamed from: e */
        public static final byte[] f553e = {0, 0, 1, 104, -18, 56, -128, 0, 0, 0, 0, 0, 0, 0, 0, 0};

        /* JADX INFO: renamed from: a */
        public MediaCodec f554a;

        /* JADX INFO: renamed from: b */
        public int f555b;

        /* JADX INFO: renamed from: c */
        public int f556c;

        public /* synthetic */ C0202b(int i, int i2, int i3, int i4, Surface surface, C0201a c0201a) {
            if (Build.VERSION.SDK_INT < 16 || this.f554a != null) {
                return;
            }
            this.f556c = i4;
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", i3);
                mediaFormatCreateVideoFormat.setInteger("color-format", 2135033992);
                mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(f552d));
                mediaFormatCreateVideoFormat.setByteBuffer("csd-1", ByteBuffer.wrap(f553e));
                this.f554a = MediaCodec.createDecoderByType("video/avc");
                this.f554a.configure(mediaFormatCreateVideoFormat, surface, (MediaCrypto) null, 0);
                this.f554a.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m567a() {
            if (Build.VERSION.SDK_INT >= 16) {
                MediaCodec mediaCodec = this.f554a;
                if (mediaCodec != null) {
                    try {
                        try {
                            mediaCodec.stop();
                            this.f554a.release();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        this.f554a = null;
                    } catch (Throwable th) {
                        this.f554a = null;
                        throw th;
                    }
                }
                this.f556c = 0;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m568a(byte[] bArr, int i) {
            MediaCodec mediaCodec;
            if (Build.VERSION.SDK_INT < 16 || (mediaCodec = this.f554a) == null) {
                return;
            }
            ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
            int iDequeueInputBuffer = this.f554a.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                byteBuffer.clear();
                byteBuffer.put(bArr, 0, i);
                int i2 = this.f555b;
                this.f555b = i2 + 1;
                this.f554a.queueInputBuffer(iDequeueInputBuffer, 0, i, (i2 * 1000000) / 25, 0);
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.f554a.dequeueOutputBuffer(bufferInfo, 0L);
            while (iDequeueOutputBuffer >= 0) {
                this.f554a.releaseOutputBuffer(iDequeueOutputBuffer, true);
                iDequeueOutputBuffer = this.f554a.dequeueOutputBuffer(bufferInfo, 0L);
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.coredvr.AbstractDvr$e */
    public enum EnumC0205e {
        UNKNOWN(-1),
        SUNDAY(0),
        MONDAY(1),
        TUESDAY(2),
        WEDNESDAY(3),
        THURSDAY(4),
        FRIDAY(5),
        SATURDAY(6);

        public int value;

        EnumC0205e(int i) {
            this.value = i;
        }
    }

    static {
        C0010d.m115d("idvr");
    }

    public AbstractDvr(InterfaceC0108a interfaceC0108a) {
        Application applicationM310a = C0161c.m310a();
        if (applicationM310a != null) {
            SharedPreferences sharedPreferences = applicationM310a.getSharedPreferences("dvr_settings", 0);
            this.f541g.m606i(sharedPreferences.getInt("recordTime", -1));
            this.f541g.m592c(sharedPreferences.getInt("brightness", -1));
            this.f541g.m593c(sharedPreferences.getBoolean("isReverse", false));
            this.f541g.m604h(sharedPreferences.getInt("GSensorSensitivity", -1));
            this.f541g.m586a(sharedPreferences.getInt("bright", -1));
            this.f541g.m600f(sharedPreferences.getInt("contrast", -1));
            this.f541g.m608j(sharedPreferences.getInt("saturation", -1));
            this.f541g.m595d(sharedPreferences.getInt("chroma", -1));
            this.f541g.m590b(sharedPreferences.getBoolean("isNightVision", false));
        }
        this.f550p = interfaceC0108a;
        this.f543i = new DvrConfig();
        Application applicationM310a2 = C0161c.m310a();
        if (applicationM310a2 != null) {
            SharedPreferences sharedPreferences2 = applicationM310a2.getSharedPreferences("dvr_config", 0);
            this.f543i.m576a(sharedPreferences2.getInt("position", 0));
            this.f543i.m577a(sharedPreferences2.getBoolean("isAudioEnable", true));
            this.f543i.m578b(sharedPreferences2.getBoolean("isGpsEnable", false));
        }
        this.f545k = new DvrStatus();
        this.f545k.m617a(this.f543i.m575a());
        this.f545k.m618a(this.f543i.m579b());
        this.f545k.m621b(this.f543i.m581c());
        String string = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recordTime", this.f541g.m605i());
            jSONObject.put("brightness", this.f541g.m591c());
            jSONObject.put("isReverse", this.f541g.m613n());
            jSONObject.put("position", this.f543i.m575a());
            jSONObject.put("isAudioEnable", this.f543i.m579b());
            jSONObject.put("isGpsEnable", this.f543i.m581c());
            string = jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.f535a = nativeCreate(this.f536b, string);
    }

    private native boolean nativeAddSurface(long j, int i, Surface surface);

    private native boolean nativeCaptureMjpeg(long j, String str);

    private native boolean nativeCaptureVideo(long j, String str, int i);

    private native boolean nativeCleanSurface(long j);

    private native void nativeCloseShareSrc(long j);

    private native void nativeCloseShareYUV(long j);

    private native void nativeCmdAny(long j, int i, int i2, byte[] bArr);

    private native boolean nativeConnect(long j, String str);

    private native int nativeCountSurface(long j);

    private native long nativeCreate(DvrCallback dvrCallback, String str);

    private native void nativeDestroy(long j);

    private native void nativeDisconnect(long j);

    private native String nativeGetDvrFilename(long j);

    private native int nativeGetDvrState(long j);

    private native int nativeGetDvrWeek(long j);

    private native String nativeGetFirmwareEdition(long j);

    private native String nativeGetFirmwareVersion(long j);

    private native int nativeGetHeight(long j);

    public static native long nativeGetRunningTimeMillis();

    private native MemoryFile nativeGetSrcMemoryFile(long j);

    private native int nativeGetWidth(long j);

    private native MemoryFile nativeGetYUVMemoryFile(long j);

    private native void nativeI2CAny(long j, int i, int i2, int i3, int i4, byte[] bArr, int i5);

    private native int nativeIdConnected(long j);

    private native boolean nativeIsConnected(long j);

    private native void nativeOpenShareSrc(long j, int i, int i2);

    private native void nativeOpenShareYUV(long j, int i, int i2);

    private native boolean nativeRemoveSurface(long j, int i);

    private native void nativeReviewHistory(long j, int i, long[] jArr, String str);

    private native void nativeSyncGps(long j, double d, double d2, float f);

    private native void nativeSyncTime(long j, int i, int i2, int i3, int i4, int i5, int i6);

    private native void nativeUpgrade(long j, String str);

    /* JADX INFO: renamed from: C */
    public ParcelFileDescriptor m554C() {
        long j = this.f535a;
        if (j == 0) {
            return null;
        }
        return C0107f.m255a(nativeGetSrcMemoryFile(j));
    }

    /* JADX INFO: renamed from: D */
    public ParcelFileDescriptor m555D() {
        long j = this.f535a;
        if (j == 0) {
            return null;
        }
        return C0107f.m255a(nativeGetYUVMemoryFile(j));
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo253E();

    /* JADX INFO: renamed from: b */
    public final synchronized void m560b(int i, Surface surface) {
        if (this.f540f.indexOfKey(i) == -1) {
            this.f540f.append(i, surface);
            if (this.f539e != null) {
                this.f539e.m567a();
                this.f539e = null;
            }
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public boolean mo249c() {
        long j = this.f535a;
        if (j == 0) {
            return false;
        }
        return nativeIsConnected(j);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: d */
    public void mo250d() {
        long j = this.f535a;
        if (j != 0) {
            nativeCleanSurface(j);
            nativeDisconnect(this.f535a);
            nativeDestroy(this.f535a);
            this.f535a = 0L;
            this.f550p = null;
            sendEmptyMessage(0);
        }
        m556a();
        m558b();
    }

    /* JADX INFO: renamed from: e */
    public void m561e(MediaItem mediaItem) {
        List<MediaItem> list = this.f547m.get(mediaItem.m651e());
        if (list != null) {
            for (MediaItem mediaItem2 : list) {
                if (mediaItem2.m655i() == mediaItem.m655i() && mediaItem2.m645b() == mediaItem.m645b()) {
                    list.remove(mediaItem2);
                    return;
                }
            }
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: f */
    public String mo61f() {
        long j = this.f535a;
        if (j == 0) {
            return null;
        }
        return nativeGetFirmwareVersion(j);
    }

    /* JADX INFO: renamed from: g */
    public void m563g(MediaItem mediaItem) {
        if (mediaItem.m655i()) {
            return;
        }
        List<MediaItem> list = this.f547m.get(mediaItem.m651e());
        if (list != null) {
            for (MediaItem mediaItem2 : list) {
                if (!mediaItem2.m655i() && mediaItem2.m645b() == mediaItem.m645b()) {
                    mediaItem2.m657k();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x02bc  */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC0108a interfaceC0108a;
        InterfaceC0108a interfaceC0108a2;
        long j;
        ReviewItem reviewItem;
        ReviewItem reviewItem2;
        long j2;
        int i = message.what;
        if (i == 33008) {
            InterfaceC0108a interfaceC0108a3 = this.f550p;
            if (interfaceC0108a3 != null) {
                interfaceC0108a3.mo180c(this);
            }
            return;
        }
        boolean z = true;
        if (i == 33023) {
            Object[] objArr = (Object[]) message.obj;
            m559b(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), (byte[]) objArr[2]);
            return;
        }
        switch (i) {
            case 0:
                mo253E();
                break;
            case 1:
                InterfaceC0108a interfaceC0108a4 = this.f550p;
                if (interfaceC0108a4 != null) {
                    interfaceC0108a4.mo188e(this);
                }
                break;
            case 2:
                this.f543i.m580c(false);
                this.f544j = 0;
                this.f541g.m596d(false);
                this.f542h = 0;
                this.f545k.m630g(false);
                this.f546l = 0;
                m558b();
                InterfaceC0108a interfaceC0108a5 = this.f550p;
                if (interfaceC0108a5 != null) {
                    interfaceC0108a5.mo160a(this);
                }
                break;
            case 3:
                int i2 = message.arg1;
                int i3 = message.arg2;
                InterfaceC0108a interfaceC0108a6 = this.f550p;
                if (interfaceC0108a6 != null) {
                    interfaceC0108a6.mo163a(this, i2, i3);
                }
                break;
            case 4:
                Object[] objArr2 = (Object[]) message.obj;
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) objArr2[0];
                int iIntValue = ((Integer) objArr2[1]).intValue();
                int iIntValue2 = ((Integer) objArr2[2]).intValue();
                int iIntValue3 = ((Integer) objArr2[3]).intValue();
                int iIntValue4 = ((Integer) objArr2[4]).intValue();
                int iIntValue5 = ((Integer) objArr2[5]).intValue();
                if (this.f548n == null) {
                    C0107f c0107f = new C0107f();
                    if (!c0107f.m258a(parcelFileDescriptor, iIntValue)) {
                        c0107f.m257a(nativeGetSrcMemoryFile(this.f535a), iIntValue);
                    }
                    this.f548n = c0107f;
                    InterfaceC0108a interfaceC0108a7 = this.f550p;
                    if (interfaceC0108a7 != null) {
                        interfaceC0108a7.mo169a(this, parcelFileDescriptor, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5);
                    }
                }
                break;
            case 5:
                C0107f c0107f2 = this.f548n;
                if (c0107f2 != null) {
                    c0107f2.m256a();
                    this.f548n = null;
                    InterfaceC0108a interfaceC0108a8 = this.f550p;
                    if (interfaceC0108a8 != null) {
                        interfaceC0108a8.mo204m(this);
                    }
                }
                break;
            case 6:
                if (this.f548n != null && (interfaceC0108a = this.f550p) != null) {
                    interfaceC0108a.mo205n(this);
                    break;
                }
                break;
            case 7:
                Object[] objArr3 = (Object[]) message.obj;
                ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) objArr3[0];
                int iIntValue6 = ((Integer) objArr3[1]).intValue();
                int iIntValue7 = ((Integer) objArr3[2]).intValue();
                int iIntValue8 = ((Integer) objArr3[3]).intValue();
                int iIntValue9 = ((Integer) objArr3[4]).intValue();
                int iIntValue10 = ((Integer) objArr3[5]).intValue();
                if (this.f549o == null) {
                    C0107f c0107f3 = new C0107f();
                    if (!c0107f3.m258a(parcelFileDescriptor2, iIntValue6)) {
                        c0107f3.m257a(nativeGetYUVMemoryFile(this.f535a), iIntValue6);
                    }
                    this.f549o = c0107f3;
                    InterfaceC0108a interfaceC0108a9 = this.f550p;
                    if (interfaceC0108a9 != null) {
                        interfaceC0108a9.mo177b(this, parcelFileDescriptor2, iIntValue6, iIntValue7, iIntValue8, iIntValue9, iIntValue10);
                    }
                }
                break;
            case 8:
                C0107f c0107f4 = this.f549o;
                if (c0107f4 != null) {
                    c0107f4.m256a();
                    this.f549o = null;
                    InterfaceC0108a interfaceC0108a10 = this.f550p;
                    if (interfaceC0108a10 != null) {
                        interfaceC0108a10.mo201k(this);
                    }
                }
                break;
            case 9:
                if (this.f549o != null && (interfaceC0108a2 = this.f550p) != null) {
                    interfaceC0108a2.mo185d(this);
                    break;
                }
                break;
            case 10:
                String str = (String) message.obj;
                InterfaceC0108a interfaceC0108a11 = this.f550p;
                if (interfaceC0108a11 != null) {
                    interfaceC0108a11.mo194g(this, str);
                }
                break;
            case 11:
                String str2 = (String) message.obj;
                InterfaceC0108a interfaceC0108a12 = this.f550p;
                if (interfaceC0108a12 != null) {
                    interfaceC0108a12.mo192f(this, str2);
                }
                break;
            case 12:
                String str3 = (String) message.obj;
                InterfaceC0108a interfaceC0108a13 = this.f550p;
                if (interfaceC0108a13 != null) {
                    interfaceC0108a13.mo172a(this, str3);
                }
                break;
            default:
                switch (i) {
                    case 32768:
                        this.f543i.m580c(true);
                        this.f541g.m596d(true);
                        InterfaceC0108a interfaceC0108a14 = this.f550p;
                        if (interfaceC0108a14 != null) {
                            interfaceC0108a14.mo174b(this);
                        }
                        break;
                    case 32769:
                        String str4 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a15 = this.f550p;
                        if (interfaceC0108a15 != null) {
                            interfaceC0108a15.mo178b(this, str4);
                        }
                        break;
                    case 32770:
                        String str5 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a16 = this.f550p;
                        if (interfaceC0108a16 != null) {
                            interfaceC0108a16.mo183c(this, str5);
                        }
                        break;
                    case 32771:
                        try {
                            JSONObject jSONObject = new JSONObject((String) message.obj);
                            this.f541g.m596d(true);
                            this.f541g.m606i(jSONObject.has("recordTime") ? jSONObject.getInt("recordTime") : -1);
                            this.f541g.m592c(jSONObject.has("brightness") ? jSONObject.getInt("brightness") : -1);
                            this.f541g.m593c(jSONObject.has("isReverse") && jSONObject.getBoolean("isReverse"));
                            this.f541g.m604h(jSONObject.has("GSensorSensitivity") ? jSONObject.getInt("GSensorSensitivity") : -1);
                            this.f541g.m586a(jSONObject.has("bright") ? jSONObject.getInt("bright") : -1);
                            this.f541g.m600f(jSONObject.has("contrast") ? jSONObject.getInt("contrast") : -1);
                            this.f541g.m608j(jSONObject.has("saturation") ? jSONObject.getInt("saturation") : -1);
                            this.f541g.m595d(jSONObject.has("chroma") ? jSONObject.getInt("chroma") : -1);
                            this.f541g.m590b(jSONObject.has("isNightVision") && jSONObject.getBoolean("isNightVision"));
                            this.f541g.m587a(jSONObject.has("isLoadedDefault") && jSONObject.getBoolean("isLoadedDefault"));
                            this.f541g.m589b(jSONObject.has("brightDefault") ? jSONObject.getInt("brightDefault") : -1);
                            this.f541g.m602g(jSONObject.has("contrastDefault") ? jSONObject.getInt("contrastDefault") : -1);
                            this.f541g.m610k(jSONObject.has("saturationDefault") ? jSONObject.getInt("saturationDefault") : -1);
                            this.f541g.m598e(jSONObject.has("chromaDefault") ? jSONObject.getInt("chromaDefault") : -1);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        int iHashCode = this.f541g.toString().hashCode();
                        if (this.f542h != iHashCode) {
                            Application applicationM310a = C0161c.m310a();
                            if (applicationM310a != null) {
                                SharedPreferences.Editor editorEdit = applicationM310a.getSharedPreferences("dvr_settings", 0).edit();
                                editorEdit.putInt("recordTime", this.f541g.m605i());
                                editorEdit.putInt("brightness", this.f541g.m591c());
                                editorEdit.putBoolean("isReverse", this.f541g.m613n());
                                editorEdit.putInt("GSensorSensitivity", this.f541g.m603h());
                                editorEdit.putInt("bright", this.f541g.m585a());
                                editorEdit.putInt("contrast", this.f541g.m599f());
                                editorEdit.putInt("saturation", this.f541g.m607j());
                                editorEdit.putInt("chroma", this.f541g.m594d());
                                editorEdit.putBoolean("isNightVision", this.f541g.m612m());
                                editorEdit.apply();
                            }
                            this.f542h = iHashCode;
                            InterfaceC0108a interfaceC0108a17 = this.f550p;
                            if (interfaceC0108a17 != null) {
                                interfaceC0108a17.mo170a(this, this.f541g);
                            }
                        }
                        break;
                    case 32772:
                        try {
                            JSONObject jSONObject2 = new JSONObject((String) message.obj);
                            this.f545k.m630g(true);
                            this.f545k.m622c(jSONObject2.has("isMulti") && jSONObject2.getBoolean("isMulti"));
                            this.f545k.m634i(jSONObject2.has("isTFExist") && jSONObject2.getBoolean("isTFExist"));
                            this.f545k.m632h(jSONObject2.has("isTFError") && jSONObject2.getBoolean("isTFError"));
                            this.f545k.m626e(jSONObject2.has("isRecording") && jSONObject2.getBoolean("isRecording"));
                            this.f545k.m628f(jSONObject2.has("isSosRecording") && jSONObject2.getBoolean("isSosRecording"));
                            this.f545k.m636j(jSONObject2.has("isTFFull") && jSONObject2.getBoolean("isTFFull"));
                            this.f545k.m638k(jSONObject2.has("isWifiConnected") && jSONObject2.getBoolean("isWifiConnected"));
                            this.f543i.m576a(jSONObject2.has("position") ? jSONObject2.getInt("position") : 0);
                            this.f543i.m577a(jSONObject2.has("isAudioEnable") && jSONObject2.getBoolean("isAudioEnable"));
                            this.f543i.m578b(jSONObject2.has("isGpsEnable") && jSONObject2.getBoolean("isGpsEnable"));
                            this.f545k.m617a(this.f543i.m575a());
                            this.f545k.m618a(this.f543i.m579b());
                            this.f545k.m621b(this.f543i.m581c());
                            DvrStatus dvrStatus = this.f545k;
                            if (!jSONObject2.has("isPlayback") || !jSONObject2.getBoolean("isPlayback")) {
                                z = false;
                            }
                            dvrStatus.m624d(z);
                            this.f545k.m620b(jSONObject2.has("week") ? jSONObject2.getInt("week") : -1);
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                        int iHashCode2 = this.f543i.toString().hashCode();
                        if (this.f544j != iHashCode2) {
                            this.f544j = iHashCode2;
                            Application applicationM310a2 = C0161c.m310a();
                            if (applicationM310a2 != null) {
                                SharedPreferences.Editor editorEdit2 = applicationM310a2.getSharedPreferences("dvr_config", 0).edit();
                                editorEdit2.putInt("position", this.f543i.m575a());
                                editorEdit2.putBoolean("isAudioEnable", this.f543i.m579b());
                                editorEdit2.putBoolean("isGpsEnable", this.f543i.m581c());
                                editorEdit2.apply();
                            }
                        }
                        int iHashCode3 = this.f545k.toString().hashCode();
                        if (this.f546l != iHashCode3) {
                            this.f546l = iHashCode3;
                            InterfaceC0108a interfaceC0108a18 = this.f550p;
                            if (interfaceC0108a18 != null) {
                                interfaceC0108a18.mo171a(this, this.f545k);
                            }
                        }
                        break;
                    case 32773:
                        int i4 = message.arg1;
                        int i5 = message.arg2;
                        InterfaceC0108a interfaceC0108a19 = this.f550p;
                        if (interfaceC0108a19 != null) {
                            interfaceC0108a19.mo176b(this, i4, i5);
                        }
                        break;
                    case 32774:
                        InterfaceC0108a interfaceC0108a20 = this.f550p;
                        if (interfaceC0108a20 != null) {
                            interfaceC0108a20.mo199j(this);
                        }
                        break;
                    case 32775:
                        InterfaceC0108a interfaceC0108a21 = this.f550p;
                        if (interfaceC0108a21 != null) {
                            interfaceC0108a21.mo193g(this);
                        }
                        break;
                    case 32776:
                        int i6 = message.arg1;
                        InterfaceC0108a interfaceC0108a22 = this.f550p;
                        if (interfaceC0108a22 != null) {
                            interfaceC0108a22.mo175b(this, i6);
                        }
                        break;
                    case 32777:
                        int i7 = message.arg1;
                        InterfaceC0108a interfaceC0108a23 = this.f550p;
                        if (interfaceC0108a23 != null) {
                            interfaceC0108a23.mo162a(this, i7);
                        }
                        break;
                    case 32778:
                        int i8 = message.arg1;
                        String str6 = (String) message.obj;
                        ArrayList arrayList = new ArrayList();
                        try {
                            JSONArray jSONArray = new JSONObject(str6).getJSONArray("list");
                            int length = jSONArray.length();
                            int iNativeGetDvrWeek = nativeGetDvrWeek(this.f535a);
                            int i9 = 0;
                            while (i9 < length) {
                                JSONObject jSONObject3 = EnumC0205e.SUNDAY.value == iNativeGetDvrWeek ? jSONArray.getJSONObject(i9) : (EnumC0205e.MONDAY.value == iNativeGetDvrWeek || EnumC0205e.TUESDAY.value == iNativeGetDvrWeek) ? jSONArray.getJSONObject((length - i9) - 1) : null;
                                if (jSONObject3 != null) {
                                    MediaItem mediaItem = new MediaItem();
                                    mediaItem.m646b(jSONObject3.has("position") ? jSONObject3.getInt("position") : -1);
                                    mediaItem.m642a(jSONObject3.has("index") ? jSONObject3.getInt("index") : -1);
                                    mediaItem.m649c(jSONObject3.has("type") ? jSONObject3.getInt("type") : -1);
                                    mediaItem.m647b(jSONObject3.has("name") ? jSONObject3.getString("name") : null);
                                    mediaItem.m643a(jSONObject3.has("datetime") ? jSONObject3.getString("datetime") : null);
                                    mediaItem.m644a(jSONObject3.has("isLock") ? jSONObject3.getBoolean("isLock") : false);
                                    if (i8 == mediaItem.m651e()) {
                                        if (-1 != mediaItem.m645b() && -1 != mediaItem.m652f() && mediaItem.m650d() != null && mediaItem.m641a() != null) {
                                            arrayList.add(mediaItem);
                                        }
                                    }
                                }
                                i9++;
                            }
                        } catch (JSONException e3) {
                            e3.printStackTrace();
                        }
                        List<MediaItem> arrayList2 = this.f547m.get(i8);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            this.f547m.append(i8, arrayList2);
                        }
                        arrayList2.addAll(arrayList);
                        InterfaceC0108a interfaceC0108a24 = this.f550p;
                        if (interfaceC0108a24 != null) {
                            interfaceC0108a24.mo166a(this, i8, arrayList);
                        }
                        break;
                    case 32779:
                        int i10 = message.arg1;
                        List<MediaItem> list = this.f547m.get(i10);
                        if (list != null) {
                            list.clear();
                        }
                        this.f547m.remove(i10);
                        InterfaceC0108a interfaceC0108a25 = this.f550p;
                        if (interfaceC0108a25 != null) {
                            interfaceC0108a25.mo181c(this, i10);
                        }
                        break;
                    case 32780:
                        int i11 = message.arg1;
                        int i12 = message.arg2;
                        InterfaceC0108a interfaceC0108a26 = this.f550p;
                        if (interfaceC0108a26 != null) {
                            interfaceC0108a26.mo186d(this, i11, i12);
                        }
                        break;
                    case 32781:
                        InterfaceC0108a interfaceC0108a27 = this.f550p;
                        if (interfaceC0108a27 != null) {
                            interfaceC0108a27.mo197i(this);
                        }
                        break;
                    case 32782:
                        InterfaceC0108a interfaceC0108a28 = this.f550p;
                        if (interfaceC0108a28 != null) {
                            interfaceC0108a28.mo206o(this);
                        }
                        break;
                    case 32783:
                        InterfaceC0108a interfaceC0108a29 = this.f550p;
                        if (interfaceC0108a29 != null) {
                            interfaceC0108a29.mo191f(this);
                        }
                        break;
                    case 32784:
                        String str7 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a30 = this.f550p;
                        if (interfaceC0108a30 != null) {
                            interfaceC0108a30.mo196h(this, str7);
                        }
                        break;
                    case 32785:
                        String str8 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a31 = this.f550p;
                        if (interfaceC0108a31 != null) {
                            interfaceC0108a31.mo190e(this, str8);
                        }
                        break;
                    case 32786:
                        String str9 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a32 = this.f550p;
                        if (interfaceC0108a32 != null) {
                            interfaceC0108a32.mo202k(this, str9);
                        }
                        break;
                    case 32787:
                        int i13 = message.arg1;
                        int i14 = message.arg2;
                        InterfaceC0108a interfaceC0108a33 = this.f550p;
                        if (interfaceC0108a33 != null) {
                            interfaceC0108a33.mo182c(this, i13, i14);
                        }
                        break;
                    case 32788:
                        String str10 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a34 = this.f550p;
                        if (interfaceC0108a34 != null) {
                            interfaceC0108a34.mo200j(this, str10);
                        }
                        break;
                    case 32789:
                        String str11 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a35 = this.f550p;
                        if (interfaceC0108a35 != null) {
                            interfaceC0108a35.mo198i(this, str11);
                        }
                        break;
                    case 32790:
                        String str12 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a36 = this.f550p;
                        if (interfaceC0108a36 != null) {
                            interfaceC0108a36.mo187d(this, str12);
                        }
                        break;
                    case 32791:
                        Object[] objArr4 = (Object[]) message.obj;
                        int iIntValue11 = ((Integer) objArr4[0]).intValue();
                        long jLongValue = ((Long) objArr4[1]).longValue();
                        String str13 = (String) objArr4[2];
                        if (this.f550p != null) {
                            if (str13 != null) {
                                try {
                                    JSONObject jSONObject4 = new JSONObject(str13);
                                    reviewItem = new ReviewItem();
                                    try {
                                        reviewItem.m664c(jSONObject4.has("position") ? jSONObject4.getInt("position") : -1);
                                        if (jSONObject4.has("time")) {
                                            j2 = jSONObject4.getLong("time");
                                            j = jLongValue;
                                        } else {
                                            j = jLongValue;
                                            j2 = 0;
                                        }
                                        try {
                                            reviewItem.m662b(j2);
                                            reviewItem.m661b(jSONObject4.has("index") ? jSONObject4.getInt("index") : -1);
                                            reviewItem.m660a(jSONObject4.has("datetime") ? jSONObject4.getString("datetime") : null);
                                            reviewItem.m658a(jSONObject4.has("duration") ? jSONObject4.getInt("duration") : 0);
                                            reviewItem.m659a(jSONObject4.has("target") ? jSONObject4.getLong("target") : 0L);
                                            reviewItem.m663b(jSONObject4.has("filename") ? jSONObject4.getString("filename") : null);
                                        } catch (JSONException e4) {
                                            e4.printStackTrace();
                                        }
                                    } catch (JSONException e5) {
                                        e5.printStackTrace();
                                        j = jLongValue;
                                    }
                                } catch (JSONException e6) {
                                    e6.printStackTrace();
                                    j = jLongValue;
                                    reviewItem = null;
                                }
                                reviewItem2 = reviewItem;
                            } else {
                                j = jLongValue;
                                reviewItem2 = null;
                            }
                            InterfaceC0108a interfaceC0108a37 = this.f550p;
                            if (interfaceC0108a37 != null) {
                                interfaceC0108a37.mo164a(this, iIntValue11, j, reviewItem2);
                            }
                        }
                        break;
                    case 32792:
                        int i15 = message.arg1;
                        String str14 = (String) message.obj;
                        InterfaceC0108a interfaceC0108a38 = this.f550p;
                        if (interfaceC0108a38 != null) {
                            interfaceC0108a38.mo165a(this, i15, str14);
                        }
                        break;
                    case 32793:
                        InterfaceC0108a interfaceC0108a39 = this.f550p;
                        if (interfaceC0108a39 != null) {
                            interfaceC0108a39.mo195h(this);
                        }
                        break;
                    case 32794:
                        int i16 = message.arg1;
                        int i17 = message.arg2;
                        InterfaceC0108a interfaceC0108a40 = this.f550p;
                        if (interfaceC0108a40 != null) {
                            interfaceC0108a40.mo189e(this, i16, i17);
                        }
                        break;
                    case 32795:
                        InterfaceC0108a interfaceC0108a41 = this.f550p;
                        if (interfaceC0108a41 != null) {
                            interfaceC0108a41.mo203l(this);
                        }
                        break;
                    case 32796:
                        Object[] objArr5 = (Object[]) message.obj;
                        float fFloatValue = ((Float) objArr5[0]).floatValue();
                        float fFloatValue2 = ((Float) objArr5[1]).floatValue();
                        float fFloatValue3 = ((Float) objArr5[2]).floatValue();
                        InterfaceC0108a interfaceC0108a42 = this.f550p;
                        if (interfaceC0108a42 != null) {
                            interfaceC0108a42.mo161a(this, fFloatValue, fFloatValue2, fFloatValue3);
                        }
                        break;
                }
                break;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: i */
    public void mo67i() {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeCloseShareSrc(j);
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m564l(int i) {
        if (this.f540f.indexOfKey(i) != -1) {
            this.f540f.remove(i);
            if (this.f539e != null && this.f539e.f556c == i) {
                this.f539e.m567a();
                this.f539e = null;
            }
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: n */
    public void mo75n() {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeCloseShareYUV(j);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: o */
    public DvrSettings mo76o() {
        return this.f541g;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: q */
    public String mo78q() {
        long j = this.f535a;
        if (j == 0) {
            return null;
        }
        return nativeGetFirmwareEdition(j);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: r */
    public int mo251r() {
        long j = this.f535a;
        if (j == 0) {
            return 0;
        }
        return nativeIdConnected(j);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: s */
    public String mo79s() {
        long j = this.f535a;
        if (j == 0) {
            return null;
        }
        return nativeGetDvrFilename(j);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: t */
    public DvrConfig mo80t() {
        return this.f543i;
    }

    @Override // android.os.Handler
    public String toString() {
        return super.toString() + "{isConnected = " + mo249c() + ", idConnected = " + mo251r() + "}";
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: w */
    public int mo83w() {
        long j = this.f535a;
        if (j == 0) {
            return 0;
        }
        return nativeGetWidth(j);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: y */
    public DvrStatus mo85y() {
        return this.f545k;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: z */
    public int mo86z() {
        long j = this.f535a;
        if (j == 0) {
            return 0;
        }
        return nativeGetHeight(j);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m557a(byte[] bArr, int i, int i2, int i3, int i4) {
        int size;
        if (this.f539e == null && (size = this.f540f.size()) > 0) {
            int i5 = size - 1;
            this.f539e = new C0202b(i2, i3, i4, this.f540f.keyAt(i5), this.f540f.valueAt(i5), null);
        }
        if (this.f539e != null) {
            this.f539e.m568a(bArr, i);
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public boolean mo55c(int i) {
        long j = this.f535a;
        if (j == 0) {
            return false;
        }
        if (EnumC0205e.MONDAY.value == nativeGetDvrWeek(j)) {
            m564l(i);
        }
        return nativeRemoveSurface(this.f535a, i);
    }

    /* JADX INFO: renamed from: f */
    public void m562f(MediaItem mediaItem) {
        if (mediaItem.m655i()) {
            return;
        }
        List<MediaItem> list = this.f547m.get(mediaItem.m651e());
        if (list != null) {
            for (MediaItem mediaItem2 : list) {
                if (!mediaItem2.m655i() && mediaItem2.m645b() == mediaItem.m645b()) {
                    mediaItem2.m656j();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.coredvr.AbstractDvr$d */
    public static final class C0204d {

        /* JADX INFO: renamed from: a */
        public AudioTrack f568a;

        /* JADX INFO: renamed from: b */
        public int f569b;

        public /* synthetic */ C0204d(int i, C0201a c0201a) {
            m573a(i);
        }

        /* JADX INFO: renamed from: a */
        public final void m573a(int i) {
            if (this.f568a == null) {
                this.f569b = i;
                this.f568a = new AudioTrack(3, this.f569b, 4, 2, AudioTrack.getMinBufferSize(this.f569b, 4, 2), 1);
                this.f568a.play();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m572a() {
            AudioTrack audioTrack = this.f568a;
            if (audioTrack != null) {
                try {
                    try {
                        audioTrack.stop();
                        this.f568a.release();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    this.f568a = null;
                } catch (Throwable th) {
                    this.f568a = null;
                    throw th;
                }
            }
            this.f569b = 0;
        }

        /* JADX INFO: renamed from: a */
        public final void m574a(byte[] bArr, int i, int i2) {
            if (i2 == 0 || bArr == null || i <= 0) {
                return;
            }
            if (this.f569b != i2) {
                m572a();
                m573a(i2);
            }
            AudioTrack audioTrack = this.f568a;
            if (audioTrack != null) {
                audioTrack.write(bArr, 0, i);
            }
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public boolean mo51b(SurfaceHolder surfaceHolder) {
        return mo42a(surfaceHolder.hashCode(), surfaceHolder.getSurface());
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public boolean mo50b(SurfaceTexture surfaceTexture) {
        return mo42a(surfaceTexture.hashCode(), new Surface(surfaceTexture));
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public void mo47b(int i, int i2) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeOpenShareSrc(j, i, i2);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: d */
    public void mo58d(String str) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeUpgrade(j, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m556a() {
        C0203c c0203c = this.f537c;
        if (c0203c != null) {
            c0203c.m569a();
            this.f537c = null;
        }
        C0204d c0204d = this.f538d;
        if (c0204d != null) {
            c0204d.m572a();
            this.f538d = null;
        }
        C0202b c0202b = this.f539e;
        if (c0202b != null) {
            c0202b.m567a();
            this.f539e = null;
        }
        this.f540f.clear();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public boolean mo52b(String str) {
        long j = this.f535a;
        if (j == 0) {
            return false;
        }
        return nativeCaptureMjpeg(j, str);
    }

    /* JADX INFO: renamed from: b */
    public final void m558b() {
        int size = this.f547m.size();
        for (int i = 0; i < size; i++) {
            this.f547m.valueAt(i).clear();
        }
        this.f547m.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m559b(int i, int i2, byte[] bArr) {
        InterfaceC0108a interfaceC0108a;
        EnumC0104c i2c = EnumC0104c.getI2C(i);
        if (i2c == null || i2c.ordinal() != 0) {
            return;
        }
        if (i2 == 0) {
            InterfaceC0108a interfaceC0108a2 = this.f550p;
            if (interfaceC0108a2 != null) {
                interfaceC0108a2.mo167a(this, EnumC0104c.getI2C(i));
                return;
            }
            return;
        }
        if (i2 != 1 || (interfaceC0108a = this.f550p) == null) {
            return;
        }
        interfaceC0108a.mo168a(this, EnumC0104c.getI2C(i), bArr);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo248a(String str) {
        long j = this.f535a;
        if (j == 0) {
            return false;
        }
        return nativeConnect(j, str);
    }

    /* JADX INFO: renamed from: com.ankai.coredvr.AbstractDvr$c */
    public static final class C0203c {

        /* JADX INFO: renamed from: d */
        public MediaMuxer f560d;

        /* JADX INFO: renamed from: f */
        public int f562f;

        /* JADX INFO: renamed from: g */
        public MediaCodec f563g;

        /* JADX INFO: renamed from: h */
        public MediaCodec.BufferInfo f564h;

        /* JADX INFO: renamed from: i */
        public int f565i;

        /* JADX INFO: renamed from: j */
        public MediaCodec f566j;

        /* JADX INFO: renamed from: k */
        public AudioRecord f567k;

        /* JADX INFO: renamed from: a */
        public int f557a = 0;

        /* JADX INFO: renamed from: b */
        public int f558b = 0;

        /* JADX INFO: renamed from: c */
        public volatile boolean f559c = false;

        /* JADX INFO: renamed from: e4 */
        public long f561e = AbstractDvr.nativeGetRunningTimeMillis();

        public /* synthetic */ C0203c(String str, int i, int i2, int i3, int i4, C0201a c0201a) {
            if (Build.VERSION.SDK_INT < 18 || this.f560d != null) {
                return;
            }
            try {
                m570a(i2, i3, i4);
                this.f560d = new MediaMuxer(str, 0);
                int i5 = Build.VERSION.SDK_INT;
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m570a(int i, int i2, int i3) {
            MediaCodecInfo codecInfoAt;
            int i4 = Build.VERSION.SDK_INT;
            if (i4 < 18 || this.f563g != null) {
                return;
            }
            int i5 = 0;
            int codecCount = MediaCodecList.getCodecCount();
            int i6 = 0;
            loop0: while (true) {
                if (i6 >= codecCount) {
                    codecInfoAt = null;
                    break;
                }
                codecInfoAt = MediaCodecList.getCodecInfoAt(i6);
                if (codecInfoAt.isEncoder()) {
                    for (String str : codecInfoAt.getSupportedTypes()) {
                        if (str.equalsIgnoreCase("video/avc")) {
                            break loop0;
                        }
                    }
                }
                i6++;
            }
            if (Build.VERSION.SDK_INT >= 18) {
                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType("video/avc");
                int i7 = 0;
                while (true) {
                    int[] iArr = capabilitiesForType.colorFormats;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    int i8 = iArr[i7];
                    if (i8 >= 19 && i8 <= 39) {
                        i5 = i8;
                        break;
                    }
                    i7++;
                }
            }
            this.f562f = i5;
            try {
                this.f563g = MediaCodec.createByCodecName(codecInfoAt.getName());
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i2, i3);
            mediaFormatCreateVideoFormat.setInteger("color-format", this.f562f);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", i);
            mediaFormatCreateVideoFormat.setInteger("bitrate", ((i2 * i3) * i) / 5);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 5);
            this.f563g.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.f563g.start();
            this.f564h = new MediaCodec.BufferInfo();
        }

        /* JADX INFO: renamed from: a */
        public final void m569a() {
            if (Build.VERSION.SDK_INT >= 18) {
                this.f559c = false;
                AudioRecord audioRecord = this.f567k;
                if (audioRecord != null) {
                    try {
                        try {
                            audioRecord.stop();
                            this.f567k.release();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        this.f567k = null;
                    } catch (Throwable th) {
                        this.f567k = null;
                        throw th;
                    }
                }
                MediaMuxer mediaMuxer = this.f560d;
                try {
                    if (mediaMuxer != null) {
                        try {
                            mediaMuxer.stop();
                            this.f560d.release();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        this.f560d = null;
                    }
                    MediaCodec mediaCodec = this.f563g;
                    if (mediaCodec != null) {
                        try {
                            try {
                                mediaCodec.stop();
                                this.f563g.release();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            this.f563g = null;
                        } catch (Throwable th2) {
                            this.f563g = null;
                            throw th2;
                        }
                    }
                    MediaCodec mediaCodec2 = this.f566j;
                    try {
                        if (mediaCodec2 != null) {
                            try {
                                mediaCodec2.stop();
                                this.f566j.release();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            this.f566j = null;
                        }
                        this.f564h = null;
                    } catch (Throwable th3) {
                        this.f566j = null;
                        throw th3;
                    }
                } catch (Throwable th4) {
                    this.f560d = null;
                    throw th4;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m571a(byte[] bArr, int i, long j) {
            MediaCodec mediaCodec;
            if (Build.VERSION.SDK_INT < 18 || (mediaCodec = this.f563g) == null || this.f560d == null) {
                return;
            }
            try {
                ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                ByteBuffer[] outputBuffers = this.f563g.getOutputBuffers();
                int iDequeueInputBuffer = this.f563g.dequeueInputBuffer(-1L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                    byteBuffer.clear();
                    byteBuffer.put(bArr, 0, i);
                    long j2 = (j - this.f561e) * 1000;
                    if (j2 < 0) {
                        j2 = 0;
                    }
                    this.f563g.queueInputBuffer(iDequeueInputBuffer, 0, i, j2, 0);
                }
                while (true) {
                    int iDequeueOutputBuffer = this.f563g.dequeueOutputBuffer(this.f564h, 0L);
                    if (iDequeueOutputBuffer >= 0) {
                        ByteBuffer byteBuffer2 = outputBuffers[iDequeueOutputBuffer];
                        if (this.f559c) {
                            this.f560d.writeSampleData(this.f565i, byteBuffer2, this.f564h);
                        }
                        this.f563g.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if ((this.f564h.flags & 4) != 0) {
                            return;
                        }
                    } else if (iDequeueOutputBuffer == -3) {
                        outputBuffers = this.f563g.getOutputBuffers();
                    } else {
                        if (iDequeueOutputBuffer != -2) {
                            return;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        this.f565i = this.f560d.addTrack(this.f563g.getOutputFormat());
                        this.f558b++;
                        if (this.f557a == 0 || this.f558b == 2) {
                            this.f560d.start();
                            this.f559c = true;
                            Log.d("MyDvr", "v[" + this.f558b + "]");
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo42a(int i, Surface surface) {
        long j = this.f535a;
        if (j == 0) {
            return false;
        }
        if (EnumC0205e.MONDAY.value == nativeGetDvrWeek(j)) {
            m560b(i, surface);
        }
        return nativeAddSurface(this.f535a, i, surface);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo44a(SurfaceHolder surfaceHolder) {
        return mo55c(surfaceHolder.hashCode());
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo43a(SurfaceTexture surfaceTexture) {
        return mo55c(surfaceTexture.hashCode());
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo34a(int i, int i2) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeOpenShareYUV(j, i, i2);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo45a(String str, int i) {
        long j = this.f535a;
        if (j == 0) {
            return false;
        }
        return nativeCaptureVideo(j, str, i);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo37a(int i, int i2, byte[] bArr) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeCmdAny(j, i, i2, bArr);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo36a(int i, int i2, int i3, int i4, byte[] bArr, int i5) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeI2CAny(j, i, i2, i3, i4, bArr, i5);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo35a(int i, int i2, int i3, int i4, int i5, int i6) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeSyncTime(j, i, i2, i3, i4, i5, i6);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo32a(double d, double d2, float f) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeSyncGps(j, d, d2, f);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo38a(int i, long[] jArr, String str) {
        long j = this.f535a;
        if (j == 0) {
            return;
        }
        nativeReviewHistory(j, i, jArr, str);
    }
}
