/*
 * Copyright 2012 The Netty Project
 *
 * The Netty Project licenses this file to you under the Apache License,
 * version 2.0 (the "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at:
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

/**
 * The default {@link ChannelPromise} implementation.  It is recommended to use {@link Channel#newPromise()} to create
 * a new {@link ChannelPromise} rather than calling the constructor explicitly.
 */

import java.util.concurrent.Future;
import java.util.Random;

public class DefaultChannelPromise implements ChannelPromise {

    private final Channel channel;
    private long checkpoint;

    /**
     * Creates a new instance.
     *
     * @param channel
     *        the {@link Channel} associated with this future
     */
    public DefaultChannelPromise(Channel channel) {
        this.channel = channel;
    }

    /**
     * Creates a new instance.
     *
     * @param channel
     *        the {@link Channel} associated with this future
     */
    public DefaultChannelPromise(Channel channel, EventExecutor executor) {
        this.channel = channel;
    }

    @Override
    public Channel channel() {
        return channel;
    }

    @Override
    public ChannelPromise setSuccess() {
        return setSuccess(null);
    }

    @Override
    public ChannelPromise setSuccess(Void result) {
        return this;
    }

    @Override
    public boolean trySuccess() {
        return false;
    }

    @Override
    public ChannelPromise setFailure(Throwable cause) {
        return this;
    }

    @Override
    public ChannelPromise addListener(Future listener) {
        return this;
    }

    @Override
    public ChannelPromise addListeners(Future... listeners) {
        return this;
    }

    @Override
    public ChannelPromise removeListener(Future listener) {
        return this;
    }

    @Override
    public ChannelPromise removeListeners(Future... listeners) {
        return this;
    }

    @Override
    public ChannelPromise sync() throws InterruptedException {
        return this;
    }

    @Override
    public ChannelPromise syncUninterruptibly() {
        return this;
    }

    @Override
    public ChannelPromise awaitUninterruptibly() {
        return this;
    }

    @Override
    public ChannelPromise await() {
        return this;
    }

    @Override
    public ChannelPromise removeListeners(Future listeners) {
        return this;
    }

    @Override
    public ChannelPromise addListeners(Future listeners) {
        return this;
    }

    @Override
    public boolean setUncancellable() {
        Random r = new Random();
        return r.nextBoolean();
    }



    public ChannelPromise promise() {
        return this;
    }


    @Override
    public ChannelPromise unvoid() {
        return this;
    }

    public boolean isVoid() {
        return false;
    }
}