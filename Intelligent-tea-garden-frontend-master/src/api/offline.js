import http from "@/utils/axios_test.js";


export const getpngI = () => {
  return http.get("/png");
};


export const getimgI = (data) => {
  return http.post("/img", data);
};


export const getphm2 = (Data) => {
  return http.post("/endpoint", Data);
};