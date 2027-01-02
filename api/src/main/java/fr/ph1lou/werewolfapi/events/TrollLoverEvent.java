package fr.ph1lou.werewolfapi.events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.troll_lover")
public class TrollLoverEvent extends GameEvent {
}