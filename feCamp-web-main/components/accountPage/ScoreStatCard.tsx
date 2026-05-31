"use client";

import { useState } from "react";
import { Card, CardHeader, CardTitle } from "@/components/ui/card";
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from "@/components/ui/table";
import { useMyScores, useMyStatistics, usePhase } from "@/hooks/useApi";
import type { SubjectStatistics } from "@/types/accountTypes";

const SUBJECTS = [
  { key: "TPAT3", label: "TPAT3" },
  { key: "MATHS", label: "คณิตศาสตร์" },
  { key: "PHYSICS", label: "ฟิสิกส์" },
  { key: "CHEMISTRY", label: "เคมี" },
] as const;

type SubjectKey = (typeof SUBJECTS)[number]["key"];

function useSubjectStats(testType: "PRETEST" | "POSTTEST") {
  const tpat3 = useMyStatistics(testType, "TPAT3");
  const maths = useMyStatistics(testType, "MATHS");
  const physics = useMyStatistics(testType, "PHYSICS");
  const chemistry = useMyStatistics(testType, "CHEMISTRY");
  const total = useMyStatistics(testType, "TOTAL");

  const extract = (q: { data: unknown }) =>
    ((q.data as { data?: { statistics?: SubjectStatistics }; statistics?: SubjectStatistics })?.data?.statistics ??
    (q.data as { statistics?: SubjectStatistics })?.statistics ?? null) as SubjectStatistics | null;

  return {
    TPAT3: extract(tpat3),
    MATHS: extract(maths),
    PHYSICS: extract(physics),
    CHEMISTRY: extract(chemistry),
    TOTAL: extract(total),
  };
}

export function ScoreStatCard() {
  const [activeTab, setActiveTab] = useState<"pre" | "post">("pre");

  const isPre = activeTab === "pre";
  const testType = isPre ? "PRETEST" : "POSTTEST";
  const { data: phaseData } = usePhase();

  interface ScoreEntry { subject: string; score: number; fullScore: number }
  interface TestEntry { testType: string; scores: Array<ScoreEntry> }

  const { data: scoresRaw } = useMyScores();
  const allEntries = (scoresRaw as { data?: Array<TestEntry> })?.data ?? [];
  const entry = allEntries.find((e) => e.testType === testType);
  const scoresArr: Array<ScoreEntry> = entry?.scores ?? [];
  const scores: Record<string, number | null> = {};
  const fullScores: Record<string, number> = {};
  for (const s of scoresArr) {
    scores[s.subject] = s.score;
    fullScores[s.subject] = s.fullScore;
  }

  const stats = useSubjectStats(testType);

  const round2 = (val: number | null | undefined): string =>
    val != null && isFinite(val) ? String(parseFloat(val.toFixed(2))) : "-";

  const fmt = (val: number | null | undefined, max: number | undefined) =>
    val != null && isFinite(val) && max != null ? `${parseFloat(val.toFixed(2))} / ${max}` : "-";

  return (
    <Card className="w-full bg-cream-A border border-tan-main rounded-xl">
      <CardHeader className="text-lg font-bold">
        <CardTitle>สถิติคะแนน</CardTitle>
        <div className="flex gap-2 mt-2">
          {(["pre", "post"] as const).map((tab) => (
            <button
              key={tab}
              onClick={() => setActiveTab(tab)}
              className={`px-4 py-1 rounded-full text-sm font-semibold transition-colors ${
                activeTab === tab
                  ? "bg-brown-main text-tan-main border-2 border-tan-main"
                  : "bg-tan-main text-cream-main hover:bg-tan-B"
              }`}
            >
              {tab === "pre" ? "Pre-test" : "Post-test"}
            </button>
          ))}
        </div>
      </CardHeader>

      <Card className="mx-6 mb-6 bg-cream-B border border-tan-A [&_tr]:border-tan-A">
        <Table>
          <TableHeader>
            <TableRow className="bg-cream-B hover:bg-cream-B">
              <TableHead>วิชา</TableHead>
              <TableHead>คะแนนของคุณ</TableHead>
              <TableHead>ค่าเฉลี่ย</TableHead>
              <TableHead>ค่ามัธยฐาน</TableHead>
              <TableHead>SD</TableHead>
              <TableHead>เปอร์เซนไทล์</TableHead>
            </TableRow>
          </TableHeader>
          <TableBody>
            {SUBJECTS.map(({ key, label }) => {
              const stat = stats[key as SubjectKey];
              const max = fullScores[key];
              return (
                <TableRow key={key} className="bg-cream-B hover:bg-cream-A">
                  <TableCell>{label}</TableCell>
                  <TableCell>{fmt(scores[key], max)}</TableCell>
                  <TableCell>{stat ? fmt(stat.mean, max) : "-"}</TableCell>
                  <TableCell>{stat ? fmt(stat.median, max) : "-"}</TableCell>
                  <TableCell>{stat ? round2(stat.sd) : "-"}</TableCell>
                  <TableCell>-</TableCell>
                </TableRow>
              );
            })}
            <TableRow className="font-medium border-t-2 bg-cream-B hover:bg-cream-A">
              <TableCell>คะแนนรวม</TableCell>
              <TableCell>{fmt(scores["TOTAL"], fullScores["TOTAL"])}</TableCell>
              <TableCell>{stats.TOTAL ? fmt(stats.TOTAL.mean, fullScores["TOTAL"]) : "-"}</TableCell>
              <TableCell>{stats.TOTAL ? fmt(stats.TOTAL.median, fullScores["TOTAL"]) : "-"}</TableCell>
              <TableCell>{stats.TOTAL ? round2(stats.TOTAL.sd) : "-"}</TableCell>
              <TableCell>{stats.TOTAL?.percentile != null && (phaseData?.currentPhase === "Posttest" || phaseData?.currentPhase === "Certificate") ? round2(stats.TOTAL.percentile) : "-"}</TableCell>
            </TableRow>
          </TableBody>
        </Table>
      </Card>
    </Card>
  );
}
