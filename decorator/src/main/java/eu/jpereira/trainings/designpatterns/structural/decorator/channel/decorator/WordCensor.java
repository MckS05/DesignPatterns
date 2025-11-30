/**
 * Copyright 2011 Joao Miguel Pereira
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package eu.jpereira.trainings.designpatterns.structural.decorator.channel.decorator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannel;

/**
 * Simple decorator that censors a list of words by replacing them with asterisks
 * of the same length.
 *
 * @author jpereira
 */
public class WordCensor extends SocialChannelDecorator {

    private final List<String> bannedWords = new ArrayList<>();

    public WordCensor(String... words) {
        if (words != null) {
            this.bannedWords.addAll(Arrays.asList(words));
        }
    }

    public WordCensor(SocialChannel decoratedChannel, String... words) {
        this(words);
        this.delegate = decoratedChannel;
    }

    @Override
    public void deliverMessage(String message) {
        if (message == null) {
            return;
        }
        String result = message;
        for (String word : bannedWords) {
            if (word == null || word.isEmpty()) {
                continue;
            }
            String replacement = repeat('*', word.length());
            result = result.replaceAll("(?i)\\b" + Pattern.quote(word) + "\\b", replacement);
        }
        if (delegate != null) {
            delegate.deliverMessage(result);
        }
    }

    private static String repeat(char c, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

}
