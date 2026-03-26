import request from "./request";

export const getAnalysisI = () => {
  return request.get({ url: "/api/analysis" });
};

export const getAnalysisStats = (params) => {
  return request.get({ url: "/api/analysis/stats", params });
};

export const getAnalysisTrend = (params) => {
  return request.get({ url: "/api/analysis/trend", params });
};

export const getAnalysisDetail = (params) => {
  return request.get({ url: "/api/analysis/detail", params });
};

export const exportAnalysisData = (params) => {
  return request.get({ url: "/api/analysis/export", params, responseType: "blob" });
};
